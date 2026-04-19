-- =============================================
-- Datos iniciales para la tienda PHANTOM
-- Se insertan automáticamente al iniciar la app
-- =============================================

-- CATEGORÍAS
INSERT INTO categorias (nombre, descripcion, imagen_url) VALUES
('Consolas', 'Consolas de videojuegos PlayStation, Xbox, Nintendo', 'Imagenes/consolatarjeta.jpg'),
('Videojuegos', 'Juegos físicos y digitales para todas las plataformas', 'Imagenes/videojuego.jpg'),
('Periféricos', 'Mouse, teclados, auriculares y accesorios gaming', 'Imagenes/mouse2.jpg'),
('Tarjetas Coleccionables', 'Cartas y coleccionables de videojuegos', 'Imagenes/tarjeta.jpg'),
('Sillas Gamer', 'Sillas ergonómicas para gaming de alta gama', 'Imagenes/silla1.jpg');

-- PRODUCTOS - Auriculares
INSERT INTO productos (nombre, marca, categoria, precio, precio_anterior, descripcion, imagen_url, stock, disponible) VALUES
('Logitech G321 Lightspeed Audífonos - Negro', 'Logitech', 'Periféricos', 279.90, NULL,
 'Auriculares gaming con tecnología Lightspeed, sonido envolvente 7.1', 'Imagenes/audifono1.jpg', 15, true),

('Logitech G325 Audífonos Inalámbricos LIGHTSPEED - Lila', 'Logitech', 'Periféricos', 399.00, NULL,
 'Auriculares inalámbricos con LIGHTSPEED, color lila, batería 29 horas', 'Imagenes/audifono2.jpg', 10, true),

('Logitech G325 Audífonos Inalámbricos LIGHTSPEED - Blanco', 'Logitech', 'Periféricos', 399.90, NULL,
 'Auriculares inalámbricos con LIGHTSPEED, color blanco, batería 29 horas', 'Imagenes/audifono3.jpg', 8, true);

-- PRODUCTOS - Teclados
INSERT INTO productos (nombre, marca, categoria, precio, precio_anterior, descripcion, imagen_url, stock, disponible) VALUES
('Redragon Ucal Pro K673 Teclado Inalámbrico Switch Rojo - Negro', 'Redragon', 'Periféricos', 329.00, NULL,
 'Teclado mecánico inalámbrico, switch rojo, RGB, conectividad triple modo', 'Imagenes/teclado1.jpg', 20, true),

('Royal Kludge RK-R87PRO Teclado Mecánico TKL Phantom - Creamy', 'Royal Kludge', 'Periféricos', 299.00, NULL,
 'Teclado mecánico TKL, diseño phantom, switches creamy suaves', 'Imagenes/teclado2.jpg', 12, true),

('Royal Kludge RK X87 Teclado BLACK NIGHT Creamy Switch', 'Royal Kludge', 'Periféricos', 229.90, NULL,
 'Teclado mecánico edición Black Night, RGB personalizable', 'Imagenes/teclado3.jpg', 18, true),

('Royal Kludge RK X87 Teclado Blackberry Mouse Creamy Switch', 'Royal Kludge', 'Periféricos', 229.90, NULL,
 'Teclado mecánico edición Blackberry, switch creamy premium', 'Imagenes/teclado4.jpg', 14, true);

-- PRODUCTOS - Mouse
INSERT INTO productos (nombre, marca, categoria, precio, precio_anterior, descripcion, imagen_url, stock, disponible) VALUES
('Logitech G Pro X Superlight 2 SE Mouse Inalámbrico - Blanco', 'Logitech', 'Periféricos', 539.00, NULL,
 'Mouse gaming ultralibero, sensor HERO 2, 25600 DPI, blanco', 'Imagenes/mouse1.jpg', 9, true),

('Logitech G Pro X Superlight 2 SE Mouse Inalámbrico - Negro', 'Logitech', 'Periféricos', 539.90, NULL,
 'Mouse gaming ultralibero, sensor HERO 2, 25600 DPI, negro', 'Imagenes/mouse2.jpg', 11, true),

('Razer Deathadder V4 Pro Mouse - Blanco', 'Razer', 'Periféricos', 779.00, NULL,
 'Mouse inalámbrico profesional, sensor Focus Pro 30K, blanco', 'Imagenes/mouse3.jpg', 6, true);

-- PRODUCTOS - Sillas
INSERT INTO productos (nombre, marca, categoria, precio, precio_anterior, descripcion, imagen_url, stock, disponible) VALUES
('Silla Gamer ThunderX3 Core Smart Modern - Negro', 'ThunderX3', 'Sillas Gamer', 1299.90, NULL,
 'Silla ergonómica gaming, soporte lumbar ajustable, reclinable 150°', 'Imagenes/silla2.jpg', 5, true),

('Silla Gamer Razer Iskur V2 X - Negro/Verde', 'Razer', 'Sillas Gamer', 1249.90, 1399.90,
 'Silla gaming premium, diseño ergonómico, soporte lumbar integrado, descuento 20%', 'Imagenes/silla3.jpg', 4, true);
