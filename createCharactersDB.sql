CREATE TABLE IF NOT EXISTS profile (
user_id BIGSERIAL PRIMARY KEY,
login VARCHAR(255) NOT NULL UNIQUE,
password_hash VARCHAR(255) NOT NULL);

CREATE TABLE IF NOT EXISTS "character" (
char_id BIGSERIAL PRIMARY KEY,
char_name VARCHAR(255) NOT NULL,
"level" INT NOT NULL,
profile_id BIGINT,
FOREIGN KEY (profile_id) REFERENCES profile(user_id)
ON DELETE SET NULL);

INSERT INTO profile (login, password_hash)
VALUES
    ('admin', 'admin_hash'),
    ('user', 'user_hash');

INSERT INTO "character" (char_name, "level", profile_id)
VALUES
    ('Warrior', 10, 1),
    ('Mage', 7, 1),
    ('Rogue', 5, 2);
