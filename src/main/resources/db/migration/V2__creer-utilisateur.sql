CREATE TABLE utilisateur (
    id  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    garage_id BIGINT       NOT NULL REFERENCES garage (id),
    nom VARCHAR(150) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    mot_de_passe VARCHAR(100) NOT NULL,
    role  VARCHAR(30)  NOT NULL
                 CHECK (role IN ('ADMIN', 'RECEPTIONNISTE', 'MECANICIEN')),
    actif  BOOLEAN      NOT NULL DEFAULT TRUE,
    cree_le  TIMESTAMPTZ  NOT NULL DEFAULT now()

);
CREATE INDEX idx_utilisateur_garage ON utilisateur (garage_id);