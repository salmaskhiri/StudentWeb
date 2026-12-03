-- TP2 - Partie 1 : base de donnees MySQL
-- Execution : mysql -u root < sql/isimm_lab2.sql

DROP DATABASE IF EXISTS isimm_lab2;
CREATE DATABASE isimm_lab2 CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE isimm_lab2;

CREATE TABLE students (
    id      INT          NOT NULL AUTO_INCREMENT,
    name    VARCHAR(60)  NOT NULL,
    section VARCHAR(20)  NOT NULL,
    grade   DOUBLE       NOT NULL,
    PRIMARY KEY (id)
);

INSERT INTO students (name, section, grade) VALUES
    ('Ali',     'GL', 15.5),
    ('Sarra',   'GL', 12.0),
    ('Youssef', 'RT', 14.0),
    ('Meriem',  'RT', 17.0);

-- Verification : la table doit contenir 4 etudiants
SELECT COUNT(*) AS nb_students FROM students;
SELECT * FROM students;
