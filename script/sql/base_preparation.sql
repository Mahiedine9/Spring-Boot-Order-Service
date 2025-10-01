-- =========================================================
--  BASE PREPARATION (rôles: ADMIN | EMPLOYEE)
-- =========================================================

-- =========================
-- UTILISATEURS (admin/employee)
-- =========================
CREATE TABLE IF NOT EXISTS user_info (
                                      id        BIGSERIAL PRIMARY KEY,
                                      name      TEXT NOT NULL,
                                      login     TEXT NOT NULL UNIQUE,                           -- email/identifiant
                                      password  TEXT NOT NULL,                                  -- stocker un hash
                                      role      TEXT NOT NULL CHECK (role IN ('ADMIN','EMPLOYEE')),
                                      active    BOOLEAN NOT NULL DEFAULT TRUE
);

-- =========================
-- PRODUITS
-- =========================
CREATE TABLE IF NOT EXISTS product (
                                       id BIGSERIAL PRIMARY KEY,
                                       ref TEXT NOT NULL UNIQUE,
                                       label TEXT NOT NULL,
                                       temperature TEXT NOT NULL CHECK (temperature IN ('courant','frais','surgelés')),
                                       aisle CHAR(1),
                                       slot  CHAR(2),
                                       CONSTRAINT uq_product_location UNIQUE (aisle, slot)
);

-- =========================
-- ZONES DE PREPARATION
-- =========================
CREATE TABLE IF NOT EXISTS prep_zone (
                                         id BIGSERIAL PRIMARY KEY,
                                         name TEXT NOT NULL,
                                         number INT NOT NULL UNIQUE,
                                         capacity INT NOT NULL CHECK (capacity > 0),
                                         temperature TEXT NOT NULL CHECK (temperature IN ('courant','frais','surgelés'))
);

-- =========================
-- CASIERS (appartiennent à une zone)
-- =========================
CREATE TABLE IF NOT EXISTS locker (
                                      id BIGSERIAL PRIMARY KEY,
                                      zone_id BIGINT NOT NULL REFERENCES prep_zone(id) ON DELETE CASCADE,
                                      locker_no TEXT NOT NULL,
                                      capacity INT NOT NULL CHECK (capacity > 0),
                                      status TEXT NOT NULL DEFAULT 'AVAILABLE'
                                          CHECK (status IN ('AVAILABLE','IN_USE','OUT_OF_ORDER')),
                                      UNIQUE (zone_id, locker_no)
);

-- =========================
-- COMMANDES ET LIGNES
-- =========================
CREATE TABLE IF NOT EXISTS customer_order (
                                              id BIGSERIAL PRIMARY KEY,
                                              customer_no TEXT NOT NULL,
                                              status TEXT NOT NULL
                                                  CHECK (status IN ('CREATED','PICKING_IN_PROGRESS','PREPARED','READY_FOR_PICKUP','DELIVERED')),
                                              slot_time TIMESTAMP,
                                              total_amount NUMERIC(12,2) NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS order_line (
                                          id BIGSERIAL PRIMARY KEY,
                                          order_id BIGINT NOT NULL REFERENCES customer_order(id) ON DELETE CASCADE,
                                          product_id BIGINT NOT NULL REFERENCES product(id),
                                          qty INT NOT NULL CHECK (qty > 0),
                                          picked_qty INT NOT NULL DEFAULT 0 CHECK (picked_qty >= 0),
                                          temp TEXT NOT NULL CHECK (temp IN ('courant','frais','surgelés'))
);

-- =========================
-- SESSION DE PREPARATION (Responsabilité unique)
-- =========================
CREATE TABLE IF NOT EXISTS order_prep_session (
                                                  id BIGSERIAL PRIMARY KEY,
                                                  order_id    BIGINT NOT NULL REFERENCES customer_order(id) ON DELETE CASCADE,
                                                  employee_id BIGINT NOT NULL REFERENCES "user"(id),        -- rôle EMPLOYEE attendu côté app
                                                  started_at  TIMESTAMP NOT NULL DEFAULT now(),
                                                  ended_at    TIMESTAMP
);

-- Une seule session ACTIVE par commande
DO $$
    BEGIN
        IF NOT EXISTS (
            SELECT 1 FROM pg_indexes WHERE indexname = 'uq_active_prep_session_per_order'
        ) THEN
            CREATE UNIQUE INDEX uq_active_prep_session_per_order
                ON order_prep_session(order_id)
                WHERE ended_at IS NULL;
        END IF;
    END $$;

-- =========================
-- AFFECTATIONS CASIERS
-- =========================
CREATE TABLE IF NOT EXISTS locker_assignment (
                                                 id BIGSERIAL PRIMARY KEY,
                                                 locker_id BIGINT NOT NULL REFERENCES locker(id) ON DELETE RESTRICT,
                                                 order_id  BIGINT NOT NULL REFERENCES customer_order(id) ON DELETE CASCADE,
                                                 prep_session_id BIGINT REFERENCES order_prep_session(id),
                                                 employee_id BIGINT REFERENCES "user"(id),                 -- aligné sur la session côté app
                                                 temp TEXT NOT NULL CHECK (temp IN ('courant','frais','surgelés')),
                                                 qty_in INT NOT NULL DEFAULT 0 CHECK (qty_in >= 0),
                                                 started_at TIMESTAMP NOT NULL DEFAULT now(),
                                                 ended_at TIMESTAMP
);

-- Un casier ne peut être actif que pour une commande à la fois
DO $$
    BEGIN
        IF NOT EXISTS (
            SELECT 1 FROM pg_indexes WHERE indexname = 'uq_active_locker_usage'
        ) THEN
            CREATE UNIQUE INDEX uq_active_locker_usage
                ON locker_assignment(locker_id)
                WHERE ended_at IS NULL;
        END IF;
    END $$;

-- =========================
-- PICKING (statut par allée)
-- =========================
CREATE TABLE IF NOT EXISTS picking_aisle_status (
                                                    aisle CHAR(1) PRIMARY KEY,
                                                    status TEXT NOT NULL CHECK (status IN ('IN_PROGRESS','DONE')),
                                                    updated_at TIMESTAMP NOT NULL DEFAULT now(),
                                                    updated_by BIGINT REFERENCES "user"(id)                   -- ADMIN/EMPLOYEE
);