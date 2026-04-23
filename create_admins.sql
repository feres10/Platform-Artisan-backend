-- Script SQL pour créer les administrateurs dans PostgreSQL
-- Assurez-vous que la base de données et les tables existent d'abord

-- Créer l'admin principal
INSERT INTO users (email, password, nom, phone, enabled, created_at, updated_at, dtype)
VALUES ('admin@example.com', '$2a$10$SlVZQkozSvx8w7Ej.xz8XeY8XvXjXzX8XjXzX8XkXzX8XlXzX8Xm', 'Administrateur', '0600000001', true, NOW(), NOW(), 'Admin');

-- Récupérer l'ID de l'admin créé et l'ajouter à la table admins
INSERT INTO admins (id, first_name, last_name)
SELECT id, 'Admin', 'Principal' FROM users WHERE email = 'admin@example.com' AND dtype = 'Admin';

-- Créer l'admin secondaire
INSERT INTO users (email, password, nom, phone, enabled, created_at, updated_at, dtype)
VALUES ('admin2@example.com', '$2a$10$SlVZQkozSvx8w7Ej.xz8XeY8XvXjXzX8XjXzX8XkXzX8XlXzX8Xm', 'Administrateur', '0600000002', true, NOW(), NOW(), 'Admin');

-- Récupérer l'ID du 2e admin créé et l'ajouter à la table admins
INSERT INTO admins (id, first_name, last_name)
SELECT id, 'Admin', 'Secondaire' FROM users WHERE email = 'admin2@example.com' AND dtype = 'Admin';

-- Vérifier que les admins ont été créés
SELECT * FROM users WHERE dtype = 'Admin';
SELECT u.id, u.email, u.nom, a.first_name, a.last_name FROM users u
JOIN admins a ON u.id = a.id WHERE u.dtype = 'Admin';

-- Si vous voulez supprimer les admins (ATTENTION: à utiliser avec prudence)
-- DELETE FROM admins WHERE id IN (SELECT id FROM users WHERE email IN ('admin@example.com', 'admin2@example.com'));
-- DELETE FROM users WHERE email IN ('admin@example.com', 'admin2@example.com');

