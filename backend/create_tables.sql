-- Script de création des tables pour l'application
-- Base sur les entités JPA

-- Table utilisateurs (avec héritage SINGLE_TABLE)
CREATE TABLE IF NOT EXISTS utilisateurs (
    id BINARY(16) PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL,
    user_type VARCHAR(31) NOT NULL,
    -- Colonnes spécifiques à Ecole
    nom VARCHAR(255),
    adresse VARCHAR(255),
    `range` INT DEFAULT 0,
    INDEX idx_username (username),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table posts
CREATE TABLE IF NOT EXISTS posts (
    id BINARY(16) PRIMARY KEY,
    titre VARCHAR(255) NOT NULL,
    contenu TEXT,
    date_publication DATETIME(6) NOT NULL,
    proprietaire_id BINARY(16) NOT NULL,
    fichier_url VARCHAR(500),
    FOREIGN KEY (proprietaire_id) REFERENCES utilisateurs(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table commentaires
CREATE TABLE IF NOT EXISTS commentaires (
    id BINARY(16) PRIMARY KEY,
    contenu TEXT NOT NULL,
    date_creation DATETIME(6),
    auteur_id BINARY(16),
    post_id BINARY(16),
    parent_id BINARY(16),
    FOREIGN KEY (auteur_id) REFERENCES utilisateurs(id) ON DELETE CASCADE,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE,
    FOREIGN KEY (parent_id) REFERENCES commentaires(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table likes
CREATE TABLE IF NOT EXISTS likes (
    id BINARY(16) PRIMARY KEY,
    date_like DATETIME(6),
    auteur_id BINARY(16),
    commentaire_id BINARY(16),
    post_id BINARY(16),
    FOREIGN KEY (auteur_id) REFERENCES utilisateurs(id) ON DELETE CASCADE,
    FOREIGN KEY (commentaire_id) REFERENCES commentaires(id) ON DELETE CASCADE,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table statistiques
CREATE TABLE IF NOT EXISTS statistiques (
    id BINARY(16) PRIMARY KEY,
    nombre_likes INT DEFAULT 0,
    nombre_vues INT DEFAULT 0,
    ecole_id BINARY(16) UNIQUE,
    FOREIGN KEY (ecole_id) REFERENCES utilisateurs(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table listes_lecture
CREATE TABLE IF NOT EXISTS listes_lecture (
    id BINARY(16) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    eleve_id BINARY(16) NOT NULL UNIQUE,
    FOREIGN KEY (eleve_id) REFERENCES utilisateurs(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table listes_recherche
CREATE TABLE IF NOT EXISTS listes_recherche (
    id BINARY(16) PRIMARY KEY,
    nom VARCHAR(255),
    eleve_id BINARY(16),
    FOREIGN KEY (eleve_id) REFERENCES utilisateurs(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table de jointure eleve_abonnements (ManyToMany Eleve <-> Ecole)
CREATE TABLE IF NOT EXISTS eleve_abonnements (
    eleve_id BINARY(16) NOT NULL,
    ecole_id BINARY(16) NOT NULL,
    PRIMARY KEY (eleve_id, ecole_id),
    FOREIGN KEY (eleve_id) REFERENCES utilisateurs(id) ON DELETE CASCADE,
    FOREIGN KEY (ecole_id) REFERENCES utilisateurs(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table de jointure liste_lecture_posts (ManyToMany ListeDeLecture <-> Post)
CREATE TABLE IF NOT EXISTS liste_lecture_posts (
    liste_lecture_id BINARY(16) NOT NULL,
    post_id BINARY(16) NOT NULL,
    PRIMARY KEY (liste_lecture_id, post_id),
    FOREIGN KEY (liste_lecture_id) REFERENCES listes_lecture(id) ON DELETE CASCADE,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table de jointure liste_recherche_ecoles (ManyToMany ListeDeRecherche <-> Ecole)
CREATE TABLE IF NOT EXISTS liste_recherche_ecoles (
    liste_recherche_id BINARY(16) NOT NULL,
    ecole_id BINARY(16) NOT NULL,
    PRIMARY KEY (liste_recherche_id, ecole_id),
    FOREIGN KEY (liste_recherche_id) REFERENCES listes_recherche(id) ON DELETE CASCADE,
    FOREIGN KEY (ecole_id) REFERENCES utilisateurs(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table ecole_contacts (ElementCollection)
CREATE TABLE IF NOT EXISTS ecole_contacts (
    ecole_id BINARY(16) NOT NULL,
    contact VARCHAR(255),
    FOREIGN KEY (ecole_id) REFERENCES utilisateurs(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
