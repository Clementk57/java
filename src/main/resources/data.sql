INSERT INTO users (id, username, email) VALUES
(1, 'sly',    'sly@cooper.thieves'),
(2, 'ratchet','ratchet@vulgaris.lombax'),
(3, 'jak',    'jak@haven.city'),
(4, 'kratos', 'kratos@midgard.olympus');

INSERT INTO tasks (id, title, description, status, due_date, assignee_id) VALUES
(1, 'Vol discret au musée', 'Planifier le casse façon Sly Cooper.', 'IN_PROGRESS', CURRENT_DATE + 2, 1),
(2, 'Réparer l’OmniClé', 'Ratchet & Clank: bricolage intergalactique.', 'TODO', CURRENT_DATE + 7, 2),
(3, 'Collecte d’eco orbs', 'Jak and Daxter: optimiser la route de farm.', 'IN_PROGRESS', CURRENT_DATE + 5, 3),
(4, 'Forger la Lame du Chaos', 'God of War: améliorer l’équipement.', 'DONE', CURRENT_DATE - 1, 4),
(5, 'Casse-parano des hiboux', 'Repérer les gardes depuis les toits.', 'TODO', CURRENT_DATE + 10, 1);
