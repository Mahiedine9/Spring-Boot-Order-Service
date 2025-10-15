CREATE SCHEMA preparation_db;


CREATE SCHEMA withdrawal_db;


CREATE SCHEMA auth_db;

-- =========================================================
--  AUTH — Base de données pour les utilisateurs
-- =========================================================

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