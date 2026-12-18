-- V1__init_schema.sql
-- Esquema inicial versionado de bd_ventas (alineado con *Data.kt)

CREATE TABLE IF NOT EXISTS `cliente` (
    `IdCliente` INT UNSIGNED NOT NULL AUTO_INCREMENT,
    `Dni` VARCHAR(10) NOT NULL,
    `Nombres` VARCHAR(244) NOT NULL,
    `Direccion` VARCHAR(244) DEFAULT NULL,
    `Estado` VARCHAR(1) DEFAULT NULL,
    PRIMARY KEY (`IdCliente`),
    UNIQUE KEY `uk_cliente_dni` (`Dni`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `empleado` (
    `IdEmpleado` INT UNSIGNED NOT NULL AUTO_INCREMENT,
    `Dni` VARCHAR(10) NOT NULL,
    `Nombres` VARCHAR(255) NOT NULL,
    `Telefono` VARCHAR(15) DEFAULT NULL,
    `Estado` VARCHAR(1) DEFAULT NULL,
    `User` VARCHAR(50) DEFAULT NULL,
    PRIMARY KEY (`IdEmpleado`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `producto` (
    `IdProducto` INT UNSIGNED NOT NULL AUTO_INCREMENT,
    `Nombres` VARCHAR(244) NOT NULL,
    `Precio` DOUBLE NOT NULL,
    `Stock` INT UNSIGNED NOT NULL,
    `Estado` VARCHAR(1) NOT NULL,
    PRIMARY KEY (`IdProducto`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `ventas` (
    `IdVentas` INT UNSIGNED NOT NULL AUTO_INCREMENT,
    `IdCliente` INT UNSIGNED NOT NULL,
    `IdEmpleado` INT UNSIGNED NOT NULL,
    `NumeroSerie` VARCHAR(244) DEFAULT NULL,
    `FechaVentas` DATE DEFAULT NULL,
    `Monto` DOUBLE DEFAULT NULL,
    `Estado` VARCHAR(1) DEFAULT NULL,
    PRIMARY KEY (`IdVentas`),
    KEY `idx_ventas_empleado` (`IdEmpleado`),
    KEY `idx_ventas_cliente` (`IdCliente`),
    CONSTRAINT `fk_ventas_empleado` FOREIGN KEY (`IdEmpleado`) REFERENCES `empleado` (`IdEmpleado`),
    CONSTRAINT `fk_ventas_cliente` FOREIGN KEY (`IdCliente`) REFERENCES `cliente` (`IdCliente`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `detalle_ventas` (
    `IdDetalleVentas` INT UNSIGNED NOT NULL AUTO_INCREMENT,
    `IdVentas` INT UNSIGNED NOT NULL,
    `IdProducto` INT UNSIGNED NOT NULL,
    `Cantidad` INT UNSIGNED DEFAULT NULL,
    `PrecioVenta` DOUBLE DEFAULT NULL,
    PRIMARY KEY (`IdDetalleVentas`),
    KEY `idx_detalle_ventas` (`IdVentas`),
    KEY `idx_detalle_producto` (`IdProducto`),
    CONSTRAINT `fk_detalle_ventas_venta` FOREIGN KEY (`IdVentas`) REFERENCES `ventas` (`IdVentas`),
    CONSTRAINT `fk_detalle_ventas_producto` FOREIGN KEY (`IdProducto`) REFERENCES `producto` (`IdProducto`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
