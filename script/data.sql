-- 1. Spécialités
INSERT INTO specialites (libelle) VALUES
('Cardiologie'),
('Pédiatrie'),
('Dermatologie'),
('Médecine générale');

-- 2. Médecins
INSERT INTO medecins (nom, prenom, dateNaissance, lieuNaissance, genre) VALUES
('Rakoto', 'Jean', '1978-05-14', 'Antananarivo', 'H'),
('Randria', 'Nadia', '1985-11-22', 'Toamasina', 'F'),
('Rabe', 'Marc', '1972-03-09', 'Fianarantsoa', 'H'),
('Rasoa', 'Claire', '1990-08-30', 'Mahajanga', 'F');

-- 3. Liaison Médecins Spécialités
INSERT INTO medecins_specialites (medecin_id, specialite_id) VALUES
(1, 1), 
(1, 4),
(2, 2),
(3, 3), 
(4, 4);

-- 4. Patients
INSERT INTO patients (nom, prenom, dateNaissance, lieuNaissance, genre, contact, cin, adresse) VALUES
('Andria', 'Hery', '1995-02-18', 'Antananarivo', 'H', 341234567, 101234567890, 'Analakely'),
('Rasoamanarivo', 'Soa', '2001-07-04', 'Antsirabe', 'F', 329876543, 102987654321, 'Ivandry'),
('Ratsimba', 'Tiana', '1988-12-11', 'Toliara', 'H', NULL, NULL, 'Behoririka'),
('Razafy', 'Miora', '2018-04-25', 'Antananarivo', 'F', 334567890, NULL, 'Ambohimanarina');


--5. Etablissements Médicaux
INSERT INTO etablissements_medicaux (libelle) VALUES
  ('Hôpital Régional de Référence'),
  ('Polyclinique du Centre'),
  ('Cabinet Médical pluridisciplinaire'),
  ('Centre de Diagnostic et d''Imagerie'),
  ('Clinique Chirurgicale Nord'),
  ('Dispensaire Communautaire'),
  ('Centre de Soins Ambulatoires');

