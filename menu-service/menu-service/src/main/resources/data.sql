-- Vérifier si la table existe avant de supprimer
SET @table_exists = (SELECT COUNT(*) FROM information_schema.tables
                     WHERE table_schema = 'restaurant_menu_db' AND table_name = 'plats');

-- Si la table existe, supprimer les données
SET @sql = IF(@table_exists > 0, 'DELETE FROM plats', 'SELECT ''Table does not exist''');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Réinitialiser l'auto-incrément si la table existe
SET @sql2 = IF(@table_exists > 0, 'ALTER TABLE plats AUTO_INCREMENT = 1', 'SELECT ''Table does not exist''');
PREPARE stmt2 FROM @sql2;
EXECUTE stmt2;
DEALLOCATE PREPARE stmt2;

-- Insérer des données de test
INSERT INTO plats (nom, description, prix, categorie, est_disponible, temps_preparation, created_at, updated_at) VALUES
('Salade César', 'Salade fraîche avec poulet grillé et sauce césar', 12.50, 'ENTREE', true, 10, NOW(), NOW()),
('Soupe à l''oignon', 'Soupe traditionnelle française avec fromage gratiné', 9.00, 'ENTREE', true, 15, NOW(), NOW()),
('Steak Frites', 'Steak de bœuf 200g accompagné de frites maison', 18.90, 'PLAT_PRINCIPAL', true, 20, NOW(), NOW()),
('Poulet Curry', 'Poulet sauce curry avec riz basmati et légumes', 16.50, 'PLAT_PRINCIPAL', true, 25, NOW(), NOW()),
('Saumon Grillé', 'Filet de saumon avec purée de pommes de terre', 21.00, 'PLAT_PRINCIPAL', true, 18, NOW(), NOW()),
('Pizza Margherita', 'Pizza traditionnelle avec tomate et mozzarella', 14.50, 'PLAT_PRINCIPAL', true, 15, NOW(), NOW()),
('Tiramisu', 'Dessert italien au café et mascarpone', 7.50, 'DESSERT', true, 0, NOW(), NOW()),
('Fondant au Chocolat', 'Gâteau au chocolat fondant avec glace vanille', 8.50, 'DESSERT', true, 15, NOW(), NOW()),
('Eau Minérale', 'Bouteille 50cl', 3.00, 'BOISSON', true, 0, NOW(), NOW()),
('Coca-Cola', 'Canette 33cl', 3.50, 'BOISSON', true, 0, NOW(), NOW()),
('Vin Rouge Maison', 'Verre de vin rouge de la maison', 6.00, 'BOISSON', true, 0, NOW(), NOW()),
('Café Expresso', 'Café expresso italien', 2.50, 'BOISSON', true, 0, NOW(), NOW());

-- Message de confirmation
SELECT CONCAT('Données insérées : ', COUNT(*), ' plats') FROM plats;