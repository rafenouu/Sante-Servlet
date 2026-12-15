CREATE OR REPLACE DATABASE _sante ;
USE _sante;


----------------------------
-------PARTIE 1-------------
----------------------------

-- Patients
CREATE TABLE patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    dateNaissance DATE NOT NULL,
    lieuNaissance VARCHAR(150) NOT  NULL,
    genre ENUM('H', 'F') NOT NULL,
    contact INT DEFAULT NULL,
    cin BIGINT DEFAULT NULL,
    adresse VARCHAR(20) DEFAULT NULL
);

-- Medecins
CREATE TABLE medecins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    dateNaissance DATE NOT NULL,
    lieuNaissance VARCHAR(150) NOT  NULL,
    genre ENUM('H', 'F') NOT NULL
);

CREATE TABLE specialites (
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(100) NOT NULL
);

CREATE TABLE medecins_specialites (
    id INT AUTO_INCREMENT PRIMARY KEY,
    medecin_id INT ,
    specialite_id INT
);

-- clés etrangers medecins_specialites
ALTER TABLE medecins_specialites
ADD CONSTRAINT fk_medecins_medecins_specialites FOREIGN KEY (medecin_id) REFERENCES medecins(id),
ADD CONSTRAINT fk_specialites_medecins_specialites FOREIGN KEY (specialite_id) REFERENCES specialites(id);

----------------------------
-------PARTIE 2-------------
----------------------------

-- Consultations
CREATE TABLE consultations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    medecin_id INT NOT NULL,
    etablissement_id INT NOT NULL,
    dateConsultation DATE NOT NULL,
    symptome VARCHAR(200) NOT NULL,
    diagnostic VARCHAR(200) NOT NULL,
    temperature DECIMAL(5, 2) NOT NULL,
    poids DECIMAL(5, 2) NOT NULL,
    pulsation DECIMAL(5, 2) NOT NULL,
    pressionSystolique DECIMAL(5, 2) NOT NULL,
    pressionDiastolique DECIMAL(5, 2) NOT NULL
);

-- Etablissement Medicals
CREATE TABLE etablissements_medicaux (
  id INT AUTO_INCREMENT PRIMARY KEY,
  libelle VARCHAR(150) NOT NULL
);

-- clés etrangers consultations
ALTER TABLE consultations
ADD CONSTRAINT fk_consultations_patients FOREIGN KEY (patient_id) REFERENCES patients(id),
ADD CONSTRAINT fk_consultations_medecins FOREIGN KEY (medecin_id) REFERENCES medecins(id),
ADD CONSTRAINT fk_consultations_etablissements FOREIGN KEY (etablissement_id) REFERENCES etablissements_medicaux(id);

