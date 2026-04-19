-- =============================================
-- Schema para Base de Datos
-- =============================================

-- Tabla CATEGORIAS
DROP TABLE IF EXISTS categorias;
CREATE TABLE categorias (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL UNIQUE,
    descripcion VARCHAR(500),
    imagen_url VARCHAR(255)
);

-- Tabla PRODUCTOS
DROP TABLE IF EXISTS productos;
CREATE TABLE productos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL,
    marca VARCHAR(255) NOT NULL,
    categoria VARCHAR(255) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    precio_anterior DECIMAL(10,2),
    descripcion TEXT,
    imagen_url VARCHAR(255),
    stock INTEGER NOT NULL DEFAULT 0,
    disponible BOOLEAN NOT NULL DEFAULT true
);
