CREATE DATABASE IF NOT EXISTS hotelbooking;
USE hotelbooking;
CREATE TABLE IF NOT EXISTS hotels (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(100) NOT NULL,
 city VARCHAR(100) NOT NULL,
 address VARCHAR(255),
 description TEXT
);
INSERT INTO hotels (name,city,address,description) VALUES
('Nile View Hotel','Asyut','Corniche El Nile','Sample hotel'),
('Pyramids Hotel','Giza','Near the Pyramids','Sample hotel');
