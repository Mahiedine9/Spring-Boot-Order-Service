-- =========================================================
--  RETRAIT — Modèle conforme à ton screen + snapshot
-- =========================================================

-- =========================
-- Utilisateurs (admin | employé | client)
-- =========================
CREATE TABLE IF NOT EXISTS user_info (
                                      id        BIGSERIAL PRIMARY KEY,
                                      name      TEXT NOT NULL,
                                      login     TEXT NOT NULL UNIQUE,                           -- email/identifiant
                                      password  TEXT NOT NULL,                                  -- stocker un hash
                                      role      TEXT NOT NULL CHECK (role IN ('ADMIN','EMPLOYEE','CLIENT')),
                                      active    BOOLEAN NOT NULL DEFAULT TRUE
);

-- =========================
-- Quais (1..30) + géométrie
-- =========================
CREATE TABLE IF NOT EXISTS dock (
                                    id        BIGSERIAL PRIMARY KEY,
                                    number    INT NOT NULL UNIQUE CHECK (number BETWEEN 1 AND 30),
                                    x         INT NOT NULL,
                                    y         INT NOT NULL,
                                    length    INT NOT NULL,
                                    width     INT NOT NULL,
                                    available BOOLEAN NOT NULL DEFAULT TRUE
);

-- =========================
-- Commandes prêtes à retirer
-- =========================
CREATE TABLE IF NOT EXISTS ready_order (
                                           order_id           BIGINT PRIMARY KEY,                    -- identifiant métier
                                           total_amount       NUMERIC(12,2) NOT NULL,
                                           ready_at           TIMESTAMP NOT NULL,
                                           status             TEXT NOT NULL DEFAULT 'READY_FOR_PICKUP'
                                               CHECK (status IN ('READY_FOR_PICKUP','ASSIGNED_DOCK','DELIVERED')),
                                           dock_id            BIGINT REFERENCES dock(id),
                                           last_status_change TIMESTAMP NOT NULL DEFAULT now(),
                                           customer_user_id   BIGINT REFERENCES "user"(id)           -- client (rôle = CLIENT au niveau app)
);

CREATE INDEX IF NOT EXISTS idx_ready_order_status   ON ready_order(status);

-- =========================
-- Tickets de retrait (avec snapshot du nom client)
-- =========================
CREATE TABLE IF NOT EXISTS pickup_ticket (
                                             id                      BIGSERIAL PRIMARY KEY,
                                             order_id                BIGINT NOT NULL REFERENCES ready_order(order_id) ON DELETE CASCADE,
                                             dock_id                 BIGINT NOT NULL REFERENCES dock(id),
                                             barcode                 TEXT NOT NULL UNIQUE,             -- identifie la livraison
                                             created_at              TIMESTAMP NOT NULL DEFAULT now(),
                                             ended_at                TIMESTAMP,                        -- NULL => ticket actif
                                             customer_name_snapshot  TEXT NOT NULL                     -- NOM client au moment de l’émission
);

-- Un seul ticket ACTIF par quai
CREATE UNIQUE INDEX IF NOT EXISTS uq_active_ticket_per_dock
    ON pickup_ticket(dock_id)
    WHERE ended_at IS NULL;

-- Longueur minimale du code-barres à 8 caractères
DO $$
    BEGIN
        IF NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname = 'chk_barcode_length_min') THEN
            ALTER TABLE pickup_ticket
                ADD CONSTRAINT chk_barcode_length_min CHECK (length(barcode) >= 8);
        END IF;
    END $$;

-- =========================
-- Livraison (validation par un employé)
-- =========================
CREATE TABLE IF NOT EXISTS delivery (
                                        id           BIGSERIAL PRIMARY KEY,
                                        order_id     BIGINT NOT NULL REFERENCES ready_order(order_id) ON DELETE CASCADE,
                                        dock_id      BIGINT NOT NULL REFERENCES dock(id),
                                        employee_id  BIGINT REFERENCES "user"(id),                -- vérifier role='EMPLOYEE' côté app
                                        delivered_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_delivery_order       ON delivery(order_id);
CREATE INDEX IF NOT EXISTS idx_delivery_delivered_at ON delivery(delivered_at);