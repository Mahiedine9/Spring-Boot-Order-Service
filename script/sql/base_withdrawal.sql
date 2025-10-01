-- =========================================================
--  BASE RETRAIT DES COMMANDES
-- =========================================================

-- ===================================
-- Employés du retrait (auth simple)
-- ===================================
CREATE TABLE IF NOT EXISTS ret_employee (
                                            id BIGSERIAL PRIMARY KEY,
                                            login TEXT NOT NULL UNIQUE,
                                            password_hash TEXT NOT NULL,
                                            active BOOLEAN NOT NULL DEFAULT TRUE
);

-- ===================================
-- Quais de livraison (1..30) + géométrie
-- ===================================
CREATE TABLE IF NOT EXISTS dock (
                                    id BIGSERIAL PRIMARY KEY,
                                    number INT NOT NULL UNIQUE CHECK (number BETWEEN 1 AND 30),
                                    x INT NOT NULL,
                                    y INT NOT NULL,
                                    length INT NOT NULL,
                                    width INT NOT NULL,
                                    available BOOLEAN NOT NULL DEFAULT TRUE
);

-- ===================================
-- Commandes prêtes à retirer
-- (alimenté par l'événement OrderReadyForPickup)
-- ===================================
CREATE TABLE IF NOT EXISTS ready_order (
                                           order_id BIGINT PRIMARY KEY,                 -- identifiant métier venant de Préparation
                                           customer_no TEXT NOT NULL,                   -- numéro client (saisi à la borne)
                                           customer_name TEXT NOT NULL,                 -- nom du client (affiché/imp. ticket)
                                           total_amount NUMERIC(12,2) NOT NULL,
                                           ready_at TIMESTAMP NOT NULL,
                                           status TEXT NOT NULL DEFAULT 'READY_FOR_PICKUP'
                                               CHECK (status IN ('READY_FOR_PICKUP','ASSIGNED_DOCK','DELIVERED')),
                                           dock_id BIGINT REFERENCES dock(id),          -- quai attribué (si réservé)
                                           last_status_change TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_ready_order_status ON ready_order(status);
CREATE INDEX IF NOT EXISTS idx_ready_order_customer ON ready_order(customer_no);

-- ===================================
-- Tickets de retrait (générés à la borne)
--  - un ticket ACTIF par quai simultanément
-- ===================================
CREATE TABLE IF NOT EXISTS pickup_ticket (
                                             id BIGSERIAL PRIMARY KEY,
                                             order_id BIGINT NOT NULL REFERENCES ready_order(order_id) ON DELETE CASCADE,
                                             dock_id  BIGINT NOT NULL REFERENCES dock(id),
                                             barcode  TEXT NOT NULL UNIQUE,               -- identifie cette livraison
                                             created_at TIMESTAMP NOT NULL DEFAULT now(),
                                             ended_at TIMESTAMP,                          -- NULL => ticket actif
                                             customer_no_snapshot TEXT NOT NULL,
                                             customer_name_snapshot TEXT NOT NULL
);

-- Empêcher 2 tickets actifs sur le même quai
DO $$
    BEGIN
        IF NOT EXISTS (
            SELECT 1 FROM pg_indexes WHERE indexname = 'uq_active_ticket_per_dock'
        ) THEN
            CREATE UNIQUE INDEX uq_active_ticket_per_dock
                ON pickup_ticket(dock_id)
                WHERE ended_at IS NULL;
        END IF;
    END $$;

-- Code-barres avec longueur minimale (ex. >= 8)
DO $$
    BEGIN
        IF NOT EXISTS (
            SELECT 1 FROM pg_constraint WHERE conname = 'chk_barcode_length_min'
        ) THEN
            ALTER TABLE pickup_ticket
                ADD CONSTRAINT chk_barcode_length_min
                    CHECK (length(barcode) >= 8);
        END IF;
    END $$;

-- ===================================
-- Livraison (validation côté employé)
-- ===================================
CREATE TABLE IF NOT EXISTS delivery (
                                        id BIGSERIAL PRIMARY KEY,
                                        order_id    BIGINT NOT NULL REFERENCES ready_order(order_id) ON DELETE CASCADE,
                                        dock_id     BIGINT NOT NULL REFERENCES dock(id),
                                        employee_id BIGINT REFERENCES ret_employee(id),
                                        delivered_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_delivery_delivered_at ON delivery(delivered_at);
CREATE INDEX IF NOT EXISTS idx_delivery_order ON delivery(order_id);