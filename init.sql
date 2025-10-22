CREATE DATABASE IF NOT EXISTS activities_db;
USE activities_db;

CREATE USER IF NOT EXISTS 'activities_user'@'%' IDENTIFIED BY '1_act_Pass';
GRANT ALL PRIVILEGES ON activities_db.* TO 'activities_user'@'%';
FLUSH PRIVILEGES;

DROP TABLE IF EXISTS activity;

CREATE TABLE IF NOT EXISTS activity (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          name VARCHAR(255) NOT NULL UNIQUE,
                          description VARCHAR(1000) NOT NULL,
                          one BOOLEAN NOT NULL,
                          two BOOLEAN NOT NULL,
                          more BOOLEAN NOT NULL,
                          art BOOLEAN NOT NULL,
                          educational BOOLEAN NOT NULL,
                          motion BOOLEAN NOT NULL,
                          outdoor BOOLEAN NOT NULL,
                          indoor BOOLEAN NOT NULL,
                          in_car BOOLEAN NOT NULL,
                          summer BOOLEAN NOT NULL,
                          winter BOOLEAN NOT NULL,
                          max_time INT NOT NULL,
                          min_time INT NOT NULL
);
