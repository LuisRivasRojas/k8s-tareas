CREATE DATABASE IF NOT EXISTS tareasdb;

USE tareasdb;

CREATE TABLE IF NOT EXISTS tareas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255) NOT NULL,
    prioridad ENUM('BAJA', 'MEDIA', 'ALTA') NOT NULL,
    completada BOOLEAN NOT NULL DEFAULT FALSE,
    fecha_vencimiento DATE
);
