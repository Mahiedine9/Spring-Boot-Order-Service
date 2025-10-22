-- PREPARATION

CREATE SCHEMA preparation_db;

CREATE TABLE IF NOT EXISTS preparation_db.products
(
    id               SERIAL PRIMARY KEY,
    product_code     VARCHAR(255) UNIQUE NOT NULL,
    product_label    VARCHAR(255)        NOT NULL,
    aisle            CHAR(1),
    shelf            INT,
    storage_level    VARCHAR(50),
    product_quantity INT,
    locker_number    INT,
    picked           BOOLEAN DEFAULT FALSE,
    order_id         INT
);

CREATE TABLE IF NOT EXISTS preparation_db.preparation_zone (
                                                               id SERIAL PRIMARY KEY,
                                                               name VARCHAR(255),
                                                               number INT,
                                                               capacity INT,
                                                               storage_level VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS preparation_db.orders (
                                                     id SERIAL PRIMARY KEY,
                                                     order_number INTEGER UNIQUE NOT NULL,
                                                     status VARCHAR(50),
                                                     locker_number INTEGER
);

CREATE TABLE IF NOT EXISTS preparation_db.preparations(
    id SERIAL PRIMARY KEY,
    order_id INTEGER,
    employee_id INT,
    prepare_at TIMESTAMP
);

ALTER TABLE preparation_db.products
    ADD CONSTRAINT fk_order
        FOREIGN KEY (order_id)
            REFERENCES preparation_db.orders (id)
            ON DELETE CASCADE;

INSERT INTO preparation_db.products(product_code, product_label, aisle, shelf, storage_level, product_quantity,
                                    locker_number, picked)
VALUES ('P001', 'Bouteille d eau', 'A', 1, 'AMBIENT', 2, NULL, FALSE),
       ('P002', 'Jus de fruits', 'A', 2, 'CHILLED', 1, NULL, FALSE),
       ('P003', 'Yaourt', 'B', 1, 'CHILLED', 3, NULL, FALSE),
       ('P004', 'Pain', 'C', 1, 'AMBIENT', 1, NULL, FALSE),
       ('P005', 'Fromage', 'B', 2, 'CHILLED', 2, NULL, FALSE),
       ('P006', 'Glace vanille', 'D', 1, 'FROZEN', 4, NULL, FALSE),
       ('P007', 'Pizza surgelée', 'D', 2, 'FROZEN', 2, NULL, FALSE),
       ('P008', 'Petit pois surgelés', 'E', 1, 'FROZEN', 5, NULL, FALSE),
       ('P009', 'Filet de poisson', 'E', 2, 'FROZEN', 3, NULL, FALSE),
       ('P010', 'Bonbons', NULL, NULL, 'AMBIENT', 10, NULL, FALSE),
       ('P011', 'Chocolat', NULL, NULL, 'AMBIENT', 8, NULL, FALSE),
       ('P012', 'Poulet congelé', NULL, NULL, 'FROZEN', 6, NULL, FALSE),
       ('P013', 'Steak haché', NULL, NULL, 'FROZEN', 4, NULL, FALSE);

INSERT INTO preparation_db.preparation_zone(name, number, capacity, storage_level)
VALUES ('Ambient Zone 1', 1, 50, 'AMBIENT'),
       ('Ambient Zone 2', 2, 50, 'AMBIENT'),
       ('Chilled Zone 1', 3, 40, 'CHILLED'),
       ('Chilled Zone 2', 4, 40, 'CHILLED'),
       ('Frozen Zone 1', 5, 30, 'FROZEN'),
       ('Frozen Zone 2', 6, 30, 'FROZEN');

INSERT INTO preparation_db.orders (order_number, status, locker_number)
VALUES
    (167, 'READY_TO_DELIVER', 15),
    (165, 'READY_TO_DELIVER', 13),
    (177, 'PENDING', NULL),
    (188, 'PENDING', NULL);

UPDATE preparation_db.products SET order_id = 1 WHERE product_code IN ('P001', 'P002', 'P003');
UPDATE preparation_db.products SET order_id = 2 WHERE product_code IN ('P004', 'P005');
UPDATE preparation_db.products SET order_id = 3 WHERE product_code IN ('P006', 'P007', 'P008');
UPDATE preparation_db.products SET order_id = 4 WHERE product_code IN ('P009', 'P010', 'P011', 'P012', 'P013');

-- WITHDRAWAL

CREATE SCHEMA withdrawal_db;

CREATE TABLE IF NOT EXISTS withdrawal_db.delivery_docks
(
    number    INTEGER PRIMARY KEY,
    x         INTEGER NOT NULL,
    y         INTEGER NOT NULL,
    width     INTEGER NOT NULL,
    length    INTEGER NOT NULL,
    available BOOLEAN NOT NULL
);

INSERT INTO withdrawal_db.delivery_docks (number, x, y, width, length, available)
VALUES
    (10, 5, 8, 300, 200, TRUE),
    (13, 6, 11, 320, 220, FALSE),
    (15, 22, 20, 52, 72, FALSE),
    (30, 23, 28, 500, 300, TRUE),
    (45, 40, 12, 450, 280, TRUE)
ON CONFLICT (number) DO UPDATE
    SET x = EXCLUDED.x,
        y = EXCLUDED.y,
        width = EXCLUDED.width,
        length = EXCLUDED.length,
        available = EXCLUDED.available;


CREATE TABLE IF NOT EXISTS withdrawal_db.orders (
                                                    order_id            BIGINT PRIMARY KEY,
                                                    order_number        INTEGER UNIQUE NOT NULL,
                                                    total_amount        NUMERIC(10,2) NOT NULL,
                                                    ready_at            TIMESTAMP NULL,
                                                    status              TEXT NOT NULL CHECK (status IN ('PENDING','READY_TO_DELIVER','READY_TO_DELIVER','DELIVERED','CANCELLED')),
                                                    dock_number         INTEGER NULL,
                                                    customer_user_id    BIGINT NOT NULL,
                                                    last_status_change  TIMESTAMP NOT NULL
);

INSERT INTO withdrawal_db.orders
(order_id, order_number, total_amount, ready_at, status, dock_number, customer_user_id, last_status_change)
VALUES
    (1, 165, 50.00, NOW() - INTERVAL '2 hour', 'READY_TO_DELIVER', 13, 7, NOW() - INTERVAL '2 hour'),
    (2, 167, 75.25, NOW() - INTERVAL '3 hour', 'READY_TO_DELIVER', 15, 10, NOW() - INTERVAL '3 hour'),
    (3, 177, 120.50, NOW() - INTERVAL '1 hour', 'PENDING', NULL, 42, NOW() - INTERVAL '1 hour'),
    (4, 188, 15.75, NOW() - INTERVAL '2 day', 'DELIVERED', NULL, 99, NOW() - INTERVAL '2 day')
ON CONFLICT (order_id) DO UPDATE
    SET order_number = EXCLUDED.order_number,
        total_amount = EXCLUDED.total_amount,
        ready_at = EXCLUDED.ready_at,
        status = EXCLUDED.status,
        dock_number = EXCLUDED.dock_number,
        customer_user_id = EXCLUDED.customer_user_id,
        last_status_change = EXCLUDED.last_status_change;

CREATE TABLE IF NOT EXISTS withdrawal_db.clients (
    client_id BIGINT PRIMARY KEY,
    name      TEXT NOT NULL
);

INSERT INTO withdrawal_db.clients (client_id, name)
VALUES
    (7, 'Dupont'),
    (10, 'Moreau'),
    (42, 'Martin'),
    (99, 'Durand')
ON CONFLICT (client_id) DO UPDATE
    SET name = EXCLUDED.name;

CREATE TABLE IF NOT EXISTS withdrawal_db.pickup_tickets (
    ticket_id               BIGSERIAL PRIMARY KEY,
    order_id                BIGINT NOT NULL,
    dock_number             INTEGER NULL,
    barcode                 TEXT NOT NULL UNIQUE,
    customer_no_snapshot    TEXT,
    customer_name_snapshot  TEXT,
    created_at              TIMESTAMP NOT NULL,
    ended_at                TIMESTAMP NULL
);

CREATE INDEX IF NOT EXISTS idx_withdrawal_pickup_ticket_barcode ON withdrawal_db.pickup_tickets (barcode);

INSERT INTO withdrawal_db.pickup_tickets
(order_id, dock_number, barcode, customer_no_snapshot, customer_name_snapshot, created_at, ended_at)
VALUES
    (1, 13, 'TICKET-1001', 'CUST-7',  'Dupont', NOW() - INTERVAL '2 hour', NULL),
    (2, 15, 'TICKET-1002', 'CUST-10', 'Moreau', NOW() - INTERVAL '3 hour', NULL),
    (3, 10, 'TICKET-1003', 'CUST-42', 'Martin', NOW() - INTERVAL '1 hour', NULL),
    (4, NULL, 'TICKET-1004', 'CUST-99', 'Durand', NOW() - INTERVAL '2 day', NOW() - INTERVAL '1 day')
ON CONFLICT (barcode) DO UPDATE
    SET order_id = EXCLUDED.order_id,
        dock_number = EXCLUDED.dock_number,
        customer_no_snapshot = EXCLUDED.customer_no_snapshot,
        customer_name_snapshot = EXCLUDED.customer_name_snapshot,
        created_at = EXCLUDED.created_at,
        ended_at = EXCLUDED.ended_at;

-- AUTH

CREATE SCHEMA auth_db;

CREATE TABLE IF NOT EXISTS auth_db.employees
(
    employee_id   BIGSERIAL PRIMARY KEY,
    employee_name TEXT    NOT NULL,
    login         TEXT    NOT NULL UNIQUE,
    password      TEXT    NOT NULL,
    role          TEXT    NOT NULL CHECK (role IN ('ADMIN', 'EMPLOYEE')),
    active        BOOLEAN NOT NULL DEFAULT TRUE
);

