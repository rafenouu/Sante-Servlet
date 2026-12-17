-- 1. Spécialités
INSERT INTO specialites (libelle) VALUES
('Cardiologie'),
('Pédiatrie'),
('Dermatologie'),
('Médecine générale'),
('Gynécologie'),
('Neurologie'),
('Psychiatrie');

-- 2. Médecins
INSERT INTO medecins (nom, prenom, dateNaissance, lieuNaissance, genre) VALUES
('Aina', 'Fiarovana', '2008-02-16', 'Antsirabe', 'F'),
('Rakoto', 'Jean', '1978-05-14', 'Antananarivo', 'H'),
('Randria', 'Nadia', '1985-11-22', 'Toamasina', 'F'),
('Rabe', 'Marc', '1972-03-09', 'Fianarantsoa', 'H'),
('Rasoa', 'Claire', '1990-08-30', 'Mahajanga', 'F'),
('Rajaonarivelo', 'Hery', '1982-12-17', 'Antsirabe', 'H'),
('Rasoarimalala', 'Lalao', '1975-06-05', 'Toliara', 'F'),
('Rakotomamonjy', 'Faly', '1988-09-12', 'Antananarivo', 'H');

-- 3. Liaison Médecins Spécialités
INSERT INTO medecins_specialites (medecin_id, specialite_id) VALUES
(1, 1), (1, 4),(2, 2),(3, 3), (4, 4),(5, 5),(6, 6),(7, 7),(2, 4),(3, 1),(4, 5),(5, 2),(6, 3),(7, 4),(1, 5),(2, 6),(3, 7),(4, 1),(5, 3),(6, 2),(7, 5);

-- 4. Patients
INSERT INTO patients (nom, prenom, dateNaissance, lieuNaissance, genre, contact, cin, adresse) VALUES
('Aina', 'Fiarovana', '2008-02-16', 'Antsirabe', 'F', NULL, NULL, NULL),
('Andria', 'Hery', '1995-02-18', 'Antananarivo', 'H', 341234567, 101234567890, 'Analakely'),
('Rasoamanarivo', 'Soa', '2001-07-04', 'Antsirabe', 'F', 329876543, 102987654321, 'Ivandry'),
('Ratsimba', 'Tiana', '1988-12-11', 'Toliara', 'H', NULL, NULL, 'Behoririka'),
('Razafy', 'Miora', '2018-04-25', 'Antananarivo', 'F', 334567890, NULL, 'Ambohimanarina'),
('Rakotomalala', 'Lova', '2010-09-15', 'Fianarantsoa', 'H', 332345678, 103456789012, 'Isoraka'),
('Rajaonarivelo', 'Mamy', '1992-06-30', 'Mahajanga', 'H', NULL, NULL, 'Ankadifotsy'),
('Rasoarimalala', 'Noro', '2005-11-20', 'Toamasina', 'F', 331234567, 104567890123, 'Andavamamba'),
('Raveloson', 'Faly', '2015-03-05', 'Antananarivo', 'H', 330987654, NULL, 'Ankadindramamy'),
('Randrianarisoa', 'Lova', '1992-09-27', 'Fianarantsoa', 'F', 347654321, 105432198765, 'Isotry'),
('Ramanantsoa', 'Koto', '1984-03-15', 'Antananarivo', 'H', 321122334, 101112233445, 'Ankorondrano'),
('Razafindrabe', 'Mirana', '2004-12-02', 'Antsirabe', 'F', NULL, NULL, '67 Hectares'),
('Raveloson', 'Toky', '2021-05-18', 'Mahajanga', 'H', 339988776, NULL, 'Ambohijatovo');


--5. Etablissements Médicaux
INSERT INTO etablissements_medicaux (libelle) VALUES
  ('Hôpital Régional de Référence'),
  ('Polyclinique du Centre'),
  ('Cabinet Médical pluridisciplinaire'),
  ('Centre de Diagnostic et d''Imagerie'),
  ('Clinique Chirurgicale Nord'),
  ('Dispensaire Communautaire'),
  ('Centre de Soins Ambulatoires');

--6. Consultations
INSERT INTO consultations (
    patient_id,
    medecin_id,
    etablissement_id,
    dateConsultation,
    symptome,
    diagnostic,
    temperature,
    poids,
    pulsation,
    pressionSystolique,
    pressionDiastolique
) VALUES
(5, 1, 1, '2026-11-10', 'Palpitations et essoufflement', 'Hypertension artérielle légère', 36.80, 62.50, 88.00, 142.00, 90.00),
(6, 7, 2, '2026-11-18', 'Fièvre modérée et toux sèche', 'Bronchite aiguë', 38.40, 74.00, 94.00, 125.00, 80.00),
(7, 3, 3, '2026-12-01', 'Éruption cutanée et démangeaisons', 'Dermatite de contact', 36.70, 54.20, 76.00, 112.00, 72.00),
(8, 6, 6, '2026-12-08', 'Otalgie et irritabilité', 'Otite moyenne aiguë', 38.10, 12.40, 106.00, 98.00, 62.00),
(1, 1, 4, '2026-12-12', 'Douleur thoracique intermittente', 'Suivi cardiologique normal', 36.60, 70.00, 72.00, 120.00, 78.00);
