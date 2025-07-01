-- Database: Ucuddit

-- DROP DATABASE IF EXISTS "Ucuddit";

GRANT TEMPORARY, CONNECT ON DATABASE "Ucuddit" TO PUBLIC;

GRANT ALL ON DATABASE "Ucuddit" TO postgres;

CREATE DATABASE "Ucuddit"
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'Spanish_Uruguay.1252'
    LC_CTYPE = 'Spanish_Uruguay.1252'
    LOCALE_PROVIDER = 'libc'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;

-- Para reiniciar los auto incrementales y borrar todos los valores
TRUNCATE TABLE Post, Usuario RESTART IDENTITY;

-- Para mobile ejecutar el insert del usuario simulado
INSERT INTO Usuario (user_id, auth0id, nombre, apellido, nickname, email, imagen_url)
VALUES (
    1,
    'google-oauth2|114777802518413621858',
    'Agustin',
    'Garcia',
    'agustinaagg07',
    'agustinaagg07@gmail.com',
    'https://lh3.googleusercontent.com/a/ACg8ocLGM8vqbXeWsP7iiOq60HVS4uSdBxQOAjWiN-aPB-Armf61-nQ=s96-c'
);
