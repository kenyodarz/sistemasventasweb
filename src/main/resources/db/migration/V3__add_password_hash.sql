-- V3__add_password_hash.sql
-- SEC-01: Añade columna PasswordHash (BCrypt) para eliminar autenticación en texto plano contra Dni.

ALTER TABLE `empleado`
    ADD COLUMN `PasswordHash` VARCHAR(100) DEFAULT NULL;

-- Hash BCrypt real correspondiente a la clave de desarrollo local "123" (solo para seeds locales).
UPDATE `empleado`
SET `PasswordHash` = '$2a$10$7XbJBWk1hhIwWU2MtRwtDuLXSCngOOpBywDEBqmydmWY9Y5azM.v6'
WHERE `IdEmpleado` IN (1, 2, 3)
  AND (`PasswordHash` IS NULL OR `PasswordHash` = '');
