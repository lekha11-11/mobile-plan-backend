
CREATE DATABASE mobile_plan_db;
USE mobile_plan_db;

SELECT * FROM users;
SELECT * FROM plans; 
SELECT * FROM subscriptions;  -- ← PROBABLY EMPTY

CREATE TABLE user (id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100), email VARCHAR(100) UNIQUE, password VARCHAR(255), phone VARCHAR(20));
CREATE TABLE plan (id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100), data_limit INT, sms_limit INT, voice_minutes INT, price DOUBLE);
CREATE TABLE subscription (id BIGINT AUTO_INCREMENT PRIMARY KEY, user_id BIGINT, plan_id BIGINT, start_date DATE, end_date DATE, FOREIGN KEY (user_id) REFERENCES user(id), FOREIGN KEY (plan_id) REFERENCES plan(id));
INSERT INTO plan (name, data_limit, sms_limit, voice_minutes, price) VALUES 
('Basic Plan', 10, 100, 200, 199),
('Standard Plan', 50, 500, 1000, 499),
('Premium Plan', 100, 1000, 2000, 999);
