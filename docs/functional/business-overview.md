# Vista Funcional — Sistema de Ventas Web

## 1. ¿Qué necesidades de negocio resuelve?

El **Sistema de Ventas Web** centraliza la operación diaria de un comercio minorista para que los vendedores puedan registrar ventas de forma rápida, sin errores de inventario ni pérdida de trazabilidad:

*   **Control confiable del inventario**: evita vender productos agotados y descuenta automáticamente cada unidad vendida.
*   **Facturación ordenada y consecutiva**: asigna un número de serie único de ocho dígitos a cada venta para facilitar el seguimiento contable.
*   **Gestión centralizada de catálogos**: mantiene actualizados los registros de clientes, empleados y productos en un único lugar.
*   **Consulta ágil en mostrador**: permite ubicar a un cliente por su documento de identidad y verificar si un producto tiene existencias en segundos.

---

## 2. Actores y usuarios beneficiados

| Actor | Cómo usa el sistema | Beneficio principal |
| :--- | :--- | :--- |
| **Vendedor / Empleado de caja** | Inicia sesión con su usuario y documento, busca clientes y productos, arma el carrito y registra la venta. | Atención más rápida y cálculos automáticos sin hojas de cálculo manuales. |
| **Administrador del negocio** | Da de alta, edita o retira clientes, empleados y productos del catálogo. | Visibilidad clara de existencias y datos consistentes. |
| **Cliente final** | Es identificado por su documento al momento de la compra. | Menos errores en su comprobante y atención más fluida. |

---

## 3. Capacidades funcionales

1.  **Acceso de empleados**: validación básica de identidad por usuario y documento antes de operar el panel principal.
2.  **Gestión de clientes**: creación, consulta general, búsqueda por documento, actualización y eliminación de clientes.
3.  **Gestión de empleados**: administración del personal autorizado para registrar ventas.
4.  **Gestión de productos e inventario**: control de nombre, precio, estado y unidades disponibles en stock.
5.  **Registro de ventas**:
    *   Selección de cliente por documento.
    *   Verificación de producto con stock mayor a cero.
    *   Cálculo en tiempo real de subtotales y total.
    *   Generación de número de serie consecutivo de ocho dígitos.
    *   Guardado de la venta, su detalle por producto y descuento automático del inventario.

---

## 4. Reglas de negocio principales

*   No se puede agregar a una venta un producto inexistente o con **stock igual a cero**.
*   Cada producto incluido en una venta descuenta exactamente la cantidad vendida de su inventario.
*   Cada venta recibe un **número de serie correlativo** único de 8 dígitos (por ejemplo, `00000001`, `00000002`, etc.).
*   Todo cliente y empleado debe tener **documento de identidad** y **nombre completo** obligatorios.
*   Todo producto debe tener **nombre**, **precio**, **stock** y **estado** registrados.
*   Si se intenta registrar una operación con datos incompletos o inválidos, el sistema informa claramente qué campo debe corregirse antes de guardar.

---

## 5. Límites del alcance (*Out of Scope*)

En esta versión, el sistema **no incluye**:

*   Pasarelas de pago en línea, tarjetas ni cobro electrónico.
*   Facturación electrónica tributaria integrada con entes gubernamentales.
*   Gestión de múltiples sucursales o almacenes independientes.
*   Roles y permisos avanzados con recuperación de contraseña por correo.

---

## 6. Glosario de negocio

| Término | Significado |
| :--- | :--- |
| **Cliente** | Persona que realiza una compra y queda registrada con su documento de identidad. |
| **Empleado** | Colaborador autorizado que opera el sistema y registra las ventas. |
| **Producto** | Artículo disponible para la venta con un precio y una cantidad en inventario. |
| **Stock / Inventario** | Número de unidades disponibles de un producto para vender. |
| **Venta** | Transacción comercial registrada en una fecha, con un número de serie, cliente, vendedor y monto total. |
| **Detalle de venta** | Cada línea o renglón de una venta (qué producto, cuántas unidades y a qué precio se vendió). |
| **Número de serie** | Código consecutivo de 8 dígitos que identifica de forma ordenada cada venta. |
