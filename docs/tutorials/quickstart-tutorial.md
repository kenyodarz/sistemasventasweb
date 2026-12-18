# Tutorial: Primeros Pasos en `sistemasventasweb`

Aprende a levantar el proyecto desde cero y ejecutar tu primera venta de prueba paso a paso.

## 1. Requisitos previos
*   **JDK 25** (`java -version`)
*   **MySQL 8+** corriendo en `localhost:3306`
*   **Node.js `>=24.15.0`** *(con Node `22.x`, los scripts de `web/package.json` aplican automáticamente `tmp/fake-node-version.js`)*
*   **pnpm** (`npm i -g pnpm`)

## 2. Crear la base de datos
```sql
CREATE DATABASE bd_ventas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## 3. Arrancar el Backend (Spring Boot 4.1 + Kotlin 2.4)
En la raíz del repositorio:
```bash
./mvnw spring-boot:run
```
*(En Windows PowerShell: `.\mvnw.cmd spring-boot:run`.)*

Comprueba que responde abriendo:
*   Swagger UI: `http://localhost:8080/swagger-ui/index.html`
*   Salud: `http://localhost:8080/actuator/health`

## 4. Arrancar el Frontend (Angular 22)
En otra terminal:
```bash
cd web
pnpm install
pnpm start
```
Abre `http://localhost:4200`.

## 5. Probar el flujo de venta
1. Inicia sesión en `/login` con un empleado existente (por ejemplo `user: emp01`, `dni: 44444444`).
2. Ve a **Registrar Venta**.
3. Busca un cliente por DNI (`GET /api/clientes/dni/{dni}`).
4. Busca un producto con stock (`GET /api/productos/with-stock/{id}`) y agrégalo.
5. Pulsa **Generar Venta** para ver cómo se ejecuta la serie (`GET /api/ventas/serie`), la cabecera (`POST /api/ventas/save`), los detalles (`POST /api/detalle/save`) y el descuento de stock (`GET /api/productos/actualizar/{id}/{cantidad}`).
