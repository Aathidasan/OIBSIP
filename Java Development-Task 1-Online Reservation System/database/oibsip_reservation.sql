
CREATE DATABASE IF NOT EXISTS oibsip_reservation;
USE oibsip_reservation;

CREATE TABLE IF NOT EXISTS users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS trains (
    train_number VARCHAR(20) PRIMARY KEY,
    train_name VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS reservations (
    pnr BIGINT PRIMARY KEY,
    passenger_name VARCHAR(100) NOT NULL,
    train_number VARCHAR(20) NOT NULL,
    train_name VARCHAR(100) NOT NULL,
    travel_class VARCHAR(30) NOT NULL,
    journey_date DATE NOT NULL,
    source VARCHAR(50) NOT NULL,
    destination VARCHAR(50) NOT NULL
);

INSERT IGNORE INTO users (username, password)
VALUES ('admin', 'admin123');

INSERT IGNORE INTO trains (train_number, train_name)
VALUES
('1213', 'Bharath Express'),
('12631', 'Nellai Express'),
('12632', 'Nellai Express'),
('12633', 'Kanyakumari Express'),
('12634', 'Kanyakumari Express');
