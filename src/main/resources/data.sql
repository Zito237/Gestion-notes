-- Données de test pour H2 Database

-- Matières
INSERT INTO matieres (code, nom, coef) VALUES 
('MAT101', 'Mathématiques', 4),
('PHY102', 'Physique', 3),
('INF103', 'Informatique', 5),
('ANG104', 'Anglais', 2),
('ECO105', 'Économie', 3);

-- Étudiants
INSERT INTO etudiants (matricule, nom, prenom, age) VALUES 
('ETU001', 'Martin', 'Pierre', 20),
('ETU002', 'Dubois', 'Marie', 21),
('ETU003', 'Bernard', 'Jean', 22),
('ETU004', 'Thomas', 'Sophie', 19),
('ETU005', 'Robert', 'Paul', 20),
('ETU006', 'Richard', 'Julie', 21),
('ETU007', 'Petit', 'Michel', 23),
('ETU008', 'Durand', 'Claire', 20),
('ETU009', 'Leroy', 'Philippe', 22),
('ETU010', 'Moreau', 'Isabelle', 19);

-- Notes (exemples)
INSERT INTO notes (etudiant_id, matiere_id, valeur) VALUES 
(1, 1, 15.5), (1, 2, 14.0), (1, 3, 16.5), (1, 4, 12.0), (1, 5, 13.5),
(2, 1, 18.0), (2, 2, 16.5), (2, 3, 19.0), (2, 4, 17.5), (2, 5, 15.0),
(3, 1, 10.5), (3, 2, 9.5), (3, 3, 11.0), (3, 4, 8.5), (3, 5, 10.0),
(4, 1, 14.0), (4, 2, 13.5), (4, 3, 15.0), (4, 4, 12.5), (4, 5, 14.0),
(5, 1, 16.5), (5, 2, 15.0), (5, 3, 17.5), (5, 4, 14.5), (5, 5, 16.0);