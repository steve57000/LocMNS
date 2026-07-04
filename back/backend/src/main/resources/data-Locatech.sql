-- Jeu de données complet pour LOCATECH

-- -----------------------------------------------
-- Insertion dans la table USERS
-- -----------------------------------------------
INSERT INTO users (first_name, last_name, email, password, address, phone, uri, created_at, updated_at)
VALUES
    ('Alice', 'Dupont', 'alice.dupont@example.com', '$2a$10$ec0twcF5fFGYIwB74CGf5eb0ew/aze.8X4AJlIARQZDuBwOBbdV6u', '12 Rue de Paris', '0123456789', 'uri_alice', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Bob', 'Martin', 'bob.martin@example.com', '$2a$10$ec0twcF5fFGYIwB74CGf5eb0ew/aze.8X4AJlIARQZDuBwOBbdV6u', '34 Avenue de Lyon', '0987654321', 'uri_bob', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Charlie', 'Durand', 'charlie.durand@example.com', '$2a$10$ec0twcF5fFGYIwB74CGf5eb0ew/aze.8X4AJlIARQZDuBwOBbdV6u', '56 Boulevard de Marseille', '0234567891', 'uri_charlie', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('David', 'Leroy', 'david.leroy@example.com', '$2a$10$ec0twcF5fFGYIwB74CGf5eb0ew/aze.8X4AJlIARQZDuBwOBbdV6u', '78 Rue de Bordeaux', '0345678912', 'uri_david', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Eve', 'Moreau', 'eve.moreau@example.com', '$2a$10$ec0twcF5fFGYIwB74CGf5eb0ew/aze.8X4AJlIARQZDuBwOBbdV6u', '90 Avenue de Lille', '0456789123', 'uri_eve', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- -----------------------------------------------
-- Insertion dans la table NOTIFICATION
-- -----------------------------------------------
INSERT INTO notification (notification_date, message, status, type, user_id)
VALUES
    (NOW(), 'Votre demande d''emprunt a été approuvée', 'envoyé', 'info', 1),
    (NOW(), 'Nouvelle réservation confirmée', 'envoyé', 'info', 2),
    (NOW(), 'Retour non effectué à temps', 'envoyé', 'alerte', 4),
    (NOW(), 'Nouvelle demande d''emprunt à valider', 'non lu', 'action', 2),
    (NOW(), 'Réservation expirée', 'non lu', 'info', 3);

-- -----------------------------------------------
-- Insertion dans la table LOCATION
-- -----------------------------------------------
INSERT INTO location (site, floors, department)
VALUES
    ('Paris', '3', 'Informatique'),
    ('Lyon', '5', 'Maintenance');

-- -----------------------------------------------
-- Insertion dans la table EQUIPMENTCATEGORY (6 catégories)
-- -----------------------------------------------
INSERT INTO equipment_category (name, description, uri)
VALUES
    ('Ordinateur Portable', 'Idéal pour les professionnels en déplacement, les présentations et les formations, offrant mobilité et performance.', 'laptop.webp'),
    ('Tablette Tactile', 'Convient pour des présentations interactives, le travail collaboratif ou comme outil de démonstration lors d''événements.', 'tablet.webp'),
    ('Smartphone Haut de Gamme', 'Pour tester ou utiliser des applications spécifiques, réaliser des démonstrations ou pour des besoins ponctuels en communication.', 'smartphone.webp'),
    ('Casque VR', 'Casque de réalité virtuelle pour expériences immersives', 'vr-glasses.webp'),
    ('Drone Professionnel', 'Drone équipé pour prises de vue et surveillance', 'camera-drone.webp'),
    ('Imprimante 3D', 'Imprimante 3D pour prototypage et fabrication', '3d-printing.webp');

-- -----------------------------------------------
-- Insertion dans la table DOCUMENT
-- -----------------------------------------------
INSERT INTO document (title, document_type, path)
VALUES
    ('Manuel d''utilisation', 'PDF', '/docs/manual.pdf'),
    ('Guide d''installation', 'PDF', '/docs/installation.pdf'),
    ('Notice technique', 'PDF', '/docs/notice.pdf');

-- -----------------------------------------------
-- Insertion dans la table ROLE
-- -----------------------------------------------
INSERT INTO role (role_name, role_description, level)
VALUES
    ('Administrateur', 'Accès complet au système', 4),
    ('Gestionnaire', 'Peut valider les emprunts et gérer le parc', 3),
    ('Client', 'Accès basique aux services de location', 2),
    ('Stagiaire', 'Accès basique aux services de location', 1);

-- -----------------------------------------------
-- Insertion dans la table EQUIPMENTMODEL (6 modèles, un par catégorie)
-- -----------------------------------------------
INSERT INTO equipment_model (reference, uri, description)
VALUES
    ('MOD-PORT-001', 'uri_mod_portable', 'Modèle d''ordinateur portable'),
    ('MOD-TABL-001', 'uri_mod_tablette', 'Modèle de tablette tactile'),
    ('MOD-SMAR-001', 'uri_mod_smartphone', 'Modèle de smartphone haut de gamme'),
    ('MOD-VR-001', 'uri_mod_vr', 'Modèle de casque VR'),
    ('MOD-DRON-001', 'uri_mod_drone', 'Modèle de drone professionnel'),
    ('MOD-3D-001', 'uri_mod_3d', 'Modèle d''imprimante 3D');

-- -----------------------------------------------
-- Insertion dans la table STATUSISSUE
-- -----------------------------------------------
INSERT INTO status_issue (status)
VALUES
    ('En cours'),
    ('Résolu');

-- -----------------------------------------------
-- Insertion dans la table EQUIPMENTISSUE
-- -----------------------------------------------
INSERT INTO equipment_issue (status)
VALUES
    ('Bon état'),
    ('En panne');
-- -----------------------------------------------
-- Insertion dans la table EQUIPMENT (6 équipements, un par catégorie)
-- -----------------------------------------------
INSERT INTO equipment (name, warranty_expiry, purchase_date, equipment_model_id, location_id, category_id, status_issue_id)
VALUES
    ('Dell XPS 13', '2026-12-31', '2023-01-10', 1, 1, 1, 1),
    ('Apple iPad Pro', '2027-05-15', '2023-03-20', 2, 1, 2, 1),
    ('Samsung Galaxy S22', '2026-11-30', '2023-02-25', 3, 2, 3, 1),
    ('Oculus Quest 2', '2025-08-30', '2023-04-10', 4, 1, 4, 1),
    ('DJI Mavic 3', '2027-07-01', '2023-05-05', 5, 2, 5, 1),
    ('MakerBot Replicator+', '2028-01-01', '2023-06-15', 6, 2, 6, 1);

-- -----------------------------------------------
-- Insertion dans la table ISSUE
-- -----------------------------------------------
INSERT INTO issue (report_date, resolution_date, description, equipment_id, reported_by, status)
VALUES
    ('2023-09-01 10:00:00', '2023-09-02 14:00:00', 'Problème de surchauffe détecté', 1, 1, 2);

-- -----------------------------------------------
-- Insertion dans la table LOAN
-- -----------------------------------------------
INSERT INTO loan (request_date, approval_date, loan_date, due_date, return_date, reason, return_condition, manager_id, borrower_id, equipment_id)
VALUES
    ('2023-08-15 09:00:00', '2023-08-15 10:00:00', '2023-08-15 11:00:00', '2023-08-30 17:00:00', NULL, 'Besoin urgent pour projet', 'Bon état', 1, 2, 1),
-- Emprunt retourné en mauvais état (Client)
    ('2023-09-01 09:00:00', '2023-09-01 10:00:00', '2023-09-01 11:00:00', '2023-09-15 17:00:00', '2023-09-15 16:00:00', 'Démo interne', 'Écran fissuré', 2, 4, 2),

-- Emprunt en cours (Stagiaire)
    ('2023-10-05 09:00:00', '2023-10-05 10:00:00', '2023-10-05 11:00:00', '2023-10-20 17:00:00', NULL, 'Test appli mobile', NULL, 2, 3, 3);
-- Emprunt pour Bob (user_id 2)
INSERT INTO loan (request_date, approval_date, loan_date, due_date, return_date, reason, return_condition, manager_id, borrower_id, equipment_id)
VALUES ('2024-04-01 09:00:00', '2024-04-01 10:00:00', '2024-04-01 11:00:00', '2024-04-15 17:00:00', NULL, 'Test prêt pour debug', NULL, 1, 2, 1);


-- -----------------------------------------------
-- Insertion dans la table RESERVATION
-- -----------------------------------------------
INSERT INTO reservation (reservation_date, start_date, end_date, status, user_id, equipment_id)
VALUES
    ('2023-09-05 08:00:00', '2023-09-10 09:00:00', '2023-09-10 17:00:00', 'Confirmée', 3, 3),
-- Réservation future
    ('2024-06-01 08:00:00', '2024-06-10 09:00:00', '2024-06-10 17:00:00', 'Prévue', 5, 4),

-- Réservation annulée
    ('2023-12-01 08:00:00', '2023-12-10 09:00:00', '2023-12-10 17:00:00', 'Annulée', 4, 5);

-- -----------------------------------------------
-- Insertion dans la table EquipmentHistory
-- -----------------------------------------------
INSERT INTO equipment_history (modification_date, description, equipment_id)
VALUES
    ('2023-07-01 12:00:00', 'Maintenance préventive effectuée', 1),
    ('2023-08-01 15:30:00', 'Changement de batterie', 2);

-- -----------------------------------------------
-- Insertion dans la table EquipmentDocument
-- -----------------------------------------------
INSERT INTO equipment_document (document_id, equipment_model_id)
VALUES
    (1, 1),
    (2, 2),
    (3, 3);

-- -----------------------------------------------
-- Insertion dans la table UserRole
-- -----------------------------------------------
INSERT INTO user_role (user_id, role_id)
VALUES
    (1, 1), -- Alice : Administrateur
    (2, 2), -- Bob : Gestionnaire
    (3, 4), -- Charlie : Stagiaire
    (4, 3), -- David : Client
    (5, 4); -- Eve : Stagiaire
