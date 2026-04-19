-- =============================================
-- Schema para H2 Database
-- Crea las tablas necesarias para la tienda PHANTOM
-- =============================================

-- Tabla CATEGORIAS
CREATE TABLE IF NOT EXISTS categorias (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL UNIQUE,
    descripcion VARCHAR(500),
    imagen_url VARCHAR(255)
);

-- Tabla PRODUCTOS
CREATE TABLE IF NOT EXISTS productos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL,
    marca VARCHAR(255),
    categoria VARCHAR(255),
    precio DECIMAL(10,2) NOT NULL,
    precio_anterior DECIMAL(10,2),
    descripcion TEXT,
    imagen_url VARCHAR(255),
    stock INTEGER DEFAULT 0,
    disponible BOOLEAN DEFAULT true,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
