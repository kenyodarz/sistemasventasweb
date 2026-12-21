# Sistema de Diseño y Reglas UX/UI — Sistema de Ventas

Guía didáctica para estudiantes: explica **qué** decisiones de diseño se tomaron en el frontend (`web/src/styles.css`) y **por qué** funcionan.

## 1. Identidad del Producto
- **Nombre oficial:** `Sistema de Ventas` (visible en la pestaña del navegador, pantalla de login y barra de navegación; en pantallas pequeñas se abrevia a `Ventas`).
- **Tono visual:** *Punto de Venta Fresco* — profesional, cercano y legible durante jornadas largas frente a la pantalla.

## 2. Regla 60-30-10 de Color
Definida una sola vez en `:root` dentro de `web/src/styles.css` y mapeada a Tailwind CSS v4 mediante `@theme inline`:

| Proporción | Rol | Tokens | Uso |
| :--- | :--- | :--- | :--- |
| **60%** | Neutros | `--color-background` (`#fafaf9`), `--color-surface` (`#ffffff`), `--color-border` (`#e7e5e4`) | Fondos, tarjetas, tablas y formularios (dan aire y reducen fatiga visual). |
| **30%** | Marca y primario | `--color-brand` (`#134e4a`), `--color-primary` (`#0f766e`), `--color-secondary` (`#0891b2`) | Navbar, cabecera del login, botones principales (`Guardar`, `Iniciar Sesión`). |
| **10%** | Acento | `--color-accent` (`#ea580c`) | Pestaña activa, borde de marca e ícono principal. Guía la atención al instante. |

### Colores Semánticos (significado fijo en toda la app)
- **Éxito (`--color-success` `#15803d`):** confirmación de venta, estado activo, toast positivo.
- **Advertencia (`--color-warn` `#d97706`):** alertas preventivas.
- **Error / Destructivo (`--color-error` `#dc2626`):** errores de validación, botón `Eliminar`, modal de confirmación.
- **Información (`--color-info` `#0891b2`):** mensajes neutros y stock disponible.

> **Principio clave:** si un color cambia de significado entre pantallas, el usuario duda. Cambiar un valor en `:root` re-estiliza toda la aplicación de forma coherente.

## 3. Tipografía y Jerarquía
- **Títulos y marca (`h1`, `h2`, `h3`):** `Plus Jakarta Sans` — geométrica y con personalidad.
- **Cuerpo, formularios y tablas:** `Inter` — optimizada para lectura rápida de números y texto pequeño.

## 4. Sistema de Movimiento (Motion) y Accesibilidad
**Regla de oro:** *una animación explica un cambio de estado, no decora.*

| Token | Duración | Uso |
| :--- | :--- | :--- |
| `--duration-fast` | `150ms` | Hover/focus en botones, enlaces, filas e inputs. |
| `--duration-medium` | `200ms` | Entrada de dropdown de usuario, login, toasts y modales. |
| `--duration-reveal` | `240ms` | Expansión progresiva de las tarjetas del Home. |

- **Curva estándar:** `--ease-standard: cubic-bezier(0.2, 0, 0, 1)` (arranca ágil y frena suave, sin rebotes artificiales).
- **Accesibilidad (`prefers-reduced-motion`):** en `styles.css`, un bloque `@media (prefers-reduced-motion: reduce)` desactiva automáticamente animaciones y transiciones para usuarios sensibles al movimiento (WCAG 2.3.3).

## 5. Patrón de Divulgación Progresiva en `/resume/home`
Las tres tarjetas principales (*Angular*, *Sena*, *Spring*) siguen el principio de **divulgación progresiva**:
1. En reposo muestran solo **logo grande + nombre + categoría**, evitando saturar al usuario.
2. Al pasar el ratón (`:hover`) **o al navegar con teclado (`:focus-within`)**, se despliega la descripción y la acción sin mover las tarjetas vecinas (`items-start`).

## 6. Clases Reutilizables (`@layer components`)
- **Superficies:** `.surface-card`, `.surface-muted`
- **Formularios:** `.form-label`, `.form-input`
- **Botones:** `.btn`, `.btn-sm`, `.btn-primary`, `.btn-accent`, `.btn-brand`, `.btn-secondary`, `.btn-outline`, `.btn-success`, `.btn-warn-soft`, `.btn-error`, `.btn-error-soft`
- **Alertas y badges:** `.alert-*`, `.badge-*`
- **Tablas:** `.data-table`, `.data-table-head`, `.data-table-row`
- **Animaciones:** `.animate-fade-in`, `.animate-panel-in`, `.animate-toast-in`, `.card-reveal-panel`
