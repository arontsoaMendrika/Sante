CREATE DATABASE hopital;
USE hopital;

CREATE TABLE situation_matrimoniale(
    id_situation INT PRIMARY KEY AUTO_INCREMENT,
    situation VARCHAR(50) NOT NULL
);

CREATE TABLE sexe(
    id_sexe INT PRIMARY KEY AUTO_INCREMENT,
    sexe VARCHAR(10) NOT NULL
);
CREATE TABLE patient(
    id_patient INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    id_sexe INT,
    date_naissance DATE NOT NULL,
    lieu_naissance VARCHAR(50),
    nom_pere VARCHAR(50),
    nom_mere VARCHAR(50),
    nationalite VARCHAR(50) DEFAULT 'Malagasy',
    id_situation INT,
    profession VARCHAR(50),
    adresse VARCHAR(50),
    telephone VARCHAR(20),
    email VARCHAR(50),
    FOREIGN KEY (id_sexe) REFERENCES sexe(id_sexe),
    FOREIGN KEY (id_situation) REFERENCES situation_matrimoniale(id_situation)

);

INSERT INTO situation_matrimoniale (situation) VALUES 
('Celibataire'),
('Marie(e)'),
('Divorce(e)'),
('Veuf(ve)');

INSERT INTO sexe (sexe) VALUES 
('Masculin'),
('Feminin');