DROP DATABASE IF EXISTS levelup;
CREATE DATABASE levelup;
USE levelup;

-- CREACION DE TABLAS
CREATE TABLE cliente (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    direccion VARCHAR(150),
    fecha_registro DATE NOT NULL
);

CREATE TABLE categoria (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    descripcion VARCHAR(200)
);

CREATE TABLE proveedor (
    id_proveedor INT AUTO_INCREMENT PRIMARY KEY,
    nombre_empresa VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100),
    direccion VARCHAR(150)
);

CREATE TABLE producto (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(250),
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    tipo_producto VARCHAR(50) NOT NULL,
    talla VARCHAR(10),
    compania VARCHAR(100),
    id_categoria INT NOT NULL,
    id_proveedor INT NOT NULL,
    FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria),
    FOREIGN KEY (id_proveedor) REFERENCES proveedor(id_proveedor)
);

CREATE TABLE metodo_pago (
    id_metodo_pago INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    descripcion VARCHAR(150)
);

CREATE TABLE pedido (
    id_pedido INT AUTO_INCREMENT PRIMARY KEY,
    fecha_pedido DATE NOT NULL,
    estado VARCHAR(30) NOT NULL,
    total DECIMAL(10,2) NOT NULL,
    id_cliente INT NOT NULL,
    id_metodo_pago INT NOT NULL,
    FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente),
    FOREIGN KEY (id_metodo_pago) REFERENCES metodo_pago(id_metodo_pago)
);

CREATE TABLE detalle_pedido (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido INT NOT NULL,
    id_producto INT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido),
    FOREIGN KEY (id_producto) REFERENCES producto(id_producto)
);

-- INSERTAR DATOS
INSERT INTO categoria (nombre, descripcion) VALUES
('Videojuegos', 'Juegos para diferentes plataformas'),
('Ropa', 'Camisetas, sudaderas y prendas gaming'),
('Figuras', 'Figuras coleccionables de videojuegos'),
('Accesorios', 'Mandos, alfombrillas y accesorios gaming'),
('Tazas', 'Tazas y productos decorativos');

INSERT INTO proveedor (nombre_empresa, telefono, email, direccion) VALUES
('Nintendoproducto España', '910111222', 'contacto@nintendo.es', 'Madrid'),
('Sony Interactive Entertainment', '910222333', 'info@playstation.es', 'Madrid'),
('Xbox Distribución', '910333444', 'ventas@xbox.es', 'Barcelona'),
('Gaming Merch SL', '910444555', 'pedidos@gamingmerch.es', 'Valencia'),
('Pixel Store Mayoristas', '910555666', 'info@pixelstore.es', 'Sevilla');

INSERT INTO producto 
(nombre, descripcion, precio, stock, tipo_producto, talla, compania, id_categoria, id_proveedor) VALUES
('The Legend of Zelda: Tears of the Kingdom', 'Videojuego de aventura para Nintendo Switch', 59.99, 20, 'Videojuego', NULL, 'Nintendo', 1, 1),
('Super Mario Odyssey', 'Videojuego de plataformas para Nintendo Switch', 49.99, 15, 'Videojuego', NULL, 'Nintendo', 1, 1),
('God of War Ragnarok', 'Videojuego de acción y aventura para PlayStation', 69.99, 12, 'Videojuego', NULL, 'Santa Monica Studio', 1, 2),
('Halo Infinite', 'Videojuego de acción para Xbox', 39.99, 18, 'Videojuego', NULL, '343 Industries', 1, 3),
('Camiseta Zelda', 'Camiseta negra con diseño de Zelda', 19.99, 30, 'Ropa', 'M', 'Nintendo', 2, 4),
('Sudadera PlayStation', 'Sudadera azul con logo de PlayStation', 34.99, 10, 'Ropa', 'L', 'Sony', 2, 4),
('Figura Mario', 'Figura coleccionable de Mario', 24.99, 25, 'Merchandising', NULL, 'Nintendo', 3, 5),
('Figura Master Chief', 'Figura coleccionable de Halo', 29.99, 14, 'Merchandising', NULL, 'Microsoft', 3, 5),
('Mando Xbox Series', 'Mando inalámbrico para Xbox y PC', 59.99, 16, 'Accesorio', NULL, 'Microsoft', 4, 3),
('Taza Pokémon', 'Taza con diseño de Pikachu', 12.99, 40, 'Merchandising', NULL, 'The Pokémon Company', 5, 4);

INSERT INTO cliente 
(nombre, apellidos, email, telefono, direccion, fecha_registro) VALUES
('Carlos', 'García López', 'carlos.garcia@email.com', '600111222', 'Calle Mayor 12, Madrid', '2026-01-10'),
('Lucía', 'Martín Ruiz', 'lucia.martin@email.com', '600222333', 'Avenida Sol 45, Getafe', '2026-01-15'),
('David', 'Sánchez Pérez', 'david.sanchez@email.com', '600333444', 'Calle Luna 8, Leganés', '2026-02-02'),
('Marta', 'Romero Díaz', 'marta.romero@email.com', '600444555', 'Calle Real 20, Toledo', '2026-02-18'),
('Alejandro', 'Navarro Torres', 'alejandro.navarro@email.com', '600555666', 'Avenida Centro 5, Madrid', '2026-03-05');

INSERT INTO metodo_pago (nombre, descripcion) VALUES
('Tarjeta', 'Pago con tarjeta bancaria'),
('PayPal', 'Pago mediante cuenta PayPal'),
('Transferencia', 'Pago por transferencia bancaria'),
('Efectivo', 'Pago en tienda física');

INSERT INTO pedido 
(fecha_pedido, estado, total, id_cliente, id_metodo_pago) VALUES
('2026-03-10', 'Entregado', 79.98, 1, 1),
('2026-03-12', 'En preparación', 69.99, 2, 2),
('2026-03-15', 'Pendiente', 94.98, 3, 1),
('2026-03-20', 'Entregado', 42.98, 4, 4),
('2026-03-22', 'Cancelado', 59.99, 5, 3);

INSERT INTO detalle_pedido 
(id_pedido, id_producto, cantidad, precio_unitario, subtotal) VALUES
(1, 1, 1, 59.99, 59.99),
(1, 5, 1, 19.99, 19.99),

(2, 3, 1, 69.99, 69.99),

(3, 2, 1, 49.99, 49.99),
(3, 6, 1, 34.99, 34.99),
(3, 10, 1, 12.99, 12.99),

(4, 7, 1, 24.99, 24.99),
(4, 10, 1, 12.99, 12.99),
(4, 5, 1, 5.00, 5.00),

(5, 9, 1, 59.99, 59.99);

-- Pruebas para JavaFx
select * from cliente;
UPDATE producto
SET stock = 3
WHERE id_producto = 1;


