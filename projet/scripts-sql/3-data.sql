SET search_path TO projet;


-- Supprime toutes les données
DELETE FROM compte;


-- Insère les données

-- Compte

INSERT INTO compte (idcompte, pseudo, motdepasse, email, flagadmin ) VALUES 
( 1, 'geek', 'geek', 'geek@jfox.fr', TRUE ),
( 2, 'chef', 'chef', 'chef@jfox.fr', FALSE ),
( 3, 'job', 'job', 'job@jfox.fr', FALSE );

ALTER TABLE compte ALTER COLUMN idcompte RESTART WITH 4;

-- PARENTS
INSERT INTO parent (idcompte, nom, prenom, adressepostale, adresseemail, telephone, montantrestant) VALUES
(1, 'Lemoine', 'Claire', '12 rue des Lilas', 'claire.lemoine@example.com', '0601020304', 300.00),
(2, 'Morel', 'Antoine', '5 avenue Victor Hugo', 'antoine.morel@example.com', '0611223344', 150.00);

ALTER TABLE parent ALTER COLUMN idparent RESTART WITH 3;

-- CLASSES
INSERT INTO classe (niveau, capacite) VALUES
('CM1', 28),
('5e', 30),
('6e', 32);

ALTER TABLE classe ALTER COLUMN idclasse RESTART WITH 4;

-- CRENEAUX
INSERT INTO creneau (jour, plagehoraire, idclasse) VALUES
('Lundi', '08:00 - 09:00', 1),
('Mardi', '10:00 - 11:00', 2),
('Jeudi', '14:00 - 15:00', 3);

ALTER TABLE creneau ALTER COLUMN idcreneau RESTART WITH 4;

-- ENFANTS
INSERT INTO enfant (nom, prenom, datenaissance, etablissement, niveau, modepaiement, idparent, idcreneau)
VALUES (
  'Emma', 'Lemoine', '2014-03-15', 'École des Étoiles', 'CM1', 'Versement',
  (SELECT idparent FROM parent WHERE nom = 'Lemoine' AND prenom = 'Claire'),
  1
), (
  'Lucas', 'Morel', '2012-11-05', 'Collège Jules Ferry', '5e', 'Espèce',
  (SELECT idparent FROM parent WHERE nom = 'Morel' AND prenom = 'Antoine'),
  2
);


ALTER TABLE enfant ALTER COLUMN idenfant RESTART WITH 3;

-- MOUVEMENTS
INSERT INTO mouvement (montant, dateversement, idparent) VALUES
(100.00, '2024-05-10', (SELECT idparent FROM parent WHERE nom = 'Lemoine' AND prenom = 'Claire')),
(150.00, '2024-05-12', (SELECT idparent FROM parent WHERE nom = 'Morel' AND prenom = 'Antoine'));


ALTER TABLE mouvement ALTER COLUMN idmouvement RESTART WITH 3;
