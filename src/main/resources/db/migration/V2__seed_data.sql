-- V2__seed_data.sql
-- Datos semilla idempotentes para entorno local (migrados desde query.sql)

INSERT IGNORE INTO `cliente` (`IdCliente`, `Dni`, `Nombres`, `Direccion`, `Estado`) VALUES
    (17, '2', 'Juan Guerrero Solis', 'Los Alamos', '1'),
    (18, '1', 'Maria Rosas Villanueva', 'Los Laureles 234', '1'),
    (19, '3', 'Andres de Santa Cruz', 'Av. La Frontera 347', '1'),
    (20, '4', 'Andres Mendoza', 'Chosica, Lurigancho', '1');

INSERT IGNORE INTO `empleado` (`IdEmpleado`, `Dni`, `Nombres`, `Telefono`, `Estado`, `User`) VALUES
    (1, '123', 'Pedro Hernandez', '988252459', '1', 'emp01'),
    (2, '123', 'Roman Riquelme', '988252459', '1', 'Jo46'),
    (3, '123', 'Palermo Suarez', '453536458', '1', 'Em22');

INSERT IGNORE INTO `producto` (`IdProducto`, `Nombres`, `Precio`, `Stock`, `Estado`) VALUES
    (1, 'Teclado Logitech 345 Editado', 150, 99, '1'),
    (2, 'Mouse Logitech 567', 20, 98, '1'),
    (3, 'Laptop Lenovo Ideapad 520', 800, 100, '1'),
    (4, 'HeadPhones Sony M333', 500, 98, '1'),
    (7, 'Producto Nuevo w', 22, 35, '1');
