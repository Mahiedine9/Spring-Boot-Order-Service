-- =========================================================
--  PREPARATION — Base de données pour la préparation des commandes
-- =========================================================

CREATE SCHEMA preparation_db;







---------------------------------------------------------

-- =========================================================
--  WITHDRAWAL — Base de données pour les retraits des commandes
-- =========================================================

CREATE SCHEMA withdrawal_db;

CREATE TABLE IF NOT EXISTS withdrawal_db.delivery_docks (
                                                            number    INTEGER PRIMARY KEY,
                                                            x         INTEGER NOT NULL,
                                                            y         INTEGER NOT NULL,
                                                            width     INTEGER NOT NULL,
                                                            length    INTEGER NOT NULL,
                                                            available BOOLEAN NOT NULL
);

-- Données de test
INSERT INTO withdrawal_db.delivery_docks (number, x, y, width, length, available) VALUES
                                                                                      (10,  5,  8,  300, 200, TRUE),
                                                                                      (12,  6, 11,  320, 220, TRUE),
                                                                                      (27, 22, 20,   52,  72, TRUE),
                                                                                      (30, 23, 28,  500, 300, TRUE),
                                                                                      (45, 40, 12,  450, 280, FALSE)
ON CONFLICT (number) DO UPDATE
    SET x = EXCLUDED.x,
        y = EXCLUDED.y,
        width = EXCLUDED.width,
        length = EXCLUDED.length,
        available = EXCLUDED.available;

---------------------------------------------------------

-- =========================================================
--  AUTH — Base de données pour les utilisateurs
-- =========================================================

CREATE SCHEMA auth_db;

-- =========================
-- Utilisateurs (admin | employé)
-- =========================
CREATE TABLE IF NOT EXISTS auth_db.employees (
                                         employee_id    BIGSERIAL PRIMARY KEY,
                                         employee_name  TEXT NOT NULL,
                                         login         TEXT NOT NULL UNIQUE,                           -- email/identifiant
                                         password      TEXT NOT NULL,                                  -- stocker un hash
                                         role          TEXT NOT NULL CHECK (role IN ('ADMIN','EMPLOYEE')),
                                         active        BOOLEAN NOT NULL DEFAULT TRUE
);

---------------------------------------------------------