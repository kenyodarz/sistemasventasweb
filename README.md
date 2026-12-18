# Sistemas de Ventas Web (sistemasventasweb)

Aplicación web empresarial moderna para la gestión y registro de ventas. Permite administrar clientes, empleados y productos en inventario, y procesar transacciones de venta con validaciones en tiempo real, actualización automática de stock, formateo de números de serie de facturación y observabilidad basada en SRE Golden Signals.

---

## Características Principales

*   **Arquitectura Hexagonal en el Backend**: Separación clara en `domain` (modelos y puertos), `application` (servicios/casos de uso), `infrastructure` (adaptadores JPA y entrypoints REST) y `shared` (operaciones CRUD genéricas reutilizables).
*   **Manejo Global de Errores (RFC 9457)**: `@RestControllerAdvice` centralizado (`GlobalExceptionHandler`) que responde con `ProblemDetail` estándar ante errores de validación, recursos inexistentes, argumentos inválidos y excepciones no controladas.
*   **Base de Datos Relacional**: Integración con MySQL mediante Spring Data JPA e Hibernate (Spring Boot `4.1.0`, Kotlin `2.4.0`, JDK `25`) con `open-in-view: false` y credenciales parametrizadas por variables de entorno.
*   **Observabilidad SRE (Golden Signals)**: Instrumentación AOP (`GoldenSignalsAspect`) que expone métricas de **latencia**, **tráfico**, **errores** y **saturación** hacia Actuator/Prometheus, además de trazas con OpenTelemetry (`docker-compose.yml`).
*   **Frontend SPA Moderno**: Interfaz construida en Angular `22` con componentes standalone, formularios reactivos y PrimeNG `21`.
*   **Alta Cobertura de Pruebas**: **99** pruebas unitarias en el backend (JUnit 5 y Mockito) y **74** pruebas unitarias en el frontend (Vitest `4`).

*   **API REST Documentada**: Guía paso a paso con ejemplos `curl` en [API_GUIDE.md](file:///c:/Users/minaj/Work/GitHub/Apps/sistemasventasweb/docs/API_GUIDE.md) y Swagger UI interactivo.
*   **Portal de Documentación (3 Audiencias)**: [docs/index.md](file:///c:/Users/minaj/Work/GitHub/Apps/sistemasventasweb/docs/index.md) — **Funcionales**, **Líderes/PO** y **Pares Técnicos** (compatible con GitHub Pages y Backstage TechDocs).
*   **Diagramas Interactivos**: [Topología y Stack (`stack-architecture.html`)](file:///c:/Users/minaj/Work/GitHub/Apps/sistemasventasweb/docs/diagrams/stack-architecture.html) · [Capas Internas (`architecture_layers.html`)](file:///c:/Users/minaj/Work/GitHub/Apps/sistemasventasweb/docs/diagrams/architecture_layers.html) · [Secuencia Principal (`sequence_main.html`)](file:///c:/Users/minaj/Work/GitHub/Apps/sistemasventasweb/docs/diagrams/sequence_main.html) · [Flujo de Proceso (`workflow_main.html`)](file:///c:/Users/minaj/Work/GitHub/Apps/sistemasventasweb/docs/diagrams/workflow_main.html).

---

## Glosario Rápido (para quien empieza)

| Término | Explicación simple |
| :--- | :--- |
| **Arquitectura Hexagonal** | Forma de organizar el backend separando las reglas del negocio (`domain`) de los detalles técnicos como la base de datos o HTTP (`infrastructure`). Como cambiar el cargador de un celular sin cambiar el celular. |
| **Puerto y Adaptador** | El *puerto* es una interfaz ("qué necesito hacer"); el *adaptador* es la clase concreta ("cómo lo hago con MySQL o HTTP"). |
| **DTO** | Objeto sencillo que solo transporta datos entre el navegador y el servidor (como un formulario en papel), sin lógica de negocio. |
| **ORM / JPA** | Traductor automático entre objetos de Kotlin y tablas de MySQL, para no escribir SQL repetitivo en cada consulta. |
| **API REST** | Manera estándar de comunicar frontend y backend mediante URLs y verbos HTTP (`GET`, `POST`, `DELETE`). |
| **`ProblemDetail`** | Formato estándar de JSON (RFC 9457) para responder errores de forma clara y uniforme. |
| **AOP / Golden Signals** | Técnica para medir automáticamente cada petición (latencia, tráfico, errores y saturación) sin repetir código de medición en cada controlador. |
| **Guard (`LoginGuard`)** | "Portero" en Angular que revisa si el empleado inició sesión antes de dejarlo entrar a una pantalla. |

---

## Arquitectura

El sistema está dividido en dos módulos que se comunican mediante servicios REST en formato JSON, apoyados por un stack de observabilidad opcional vía Docker Compose:

1.  **Frontend (Angular 22)**: SPA estructurada en componentes standalone y servicios genéricos (`CommonService`).
2.  **Backend (Spring Boot 4.1 / Kotlin 2.4)**: API REST organizada con arquitectura hexagonal (`domain`, `application`, `infrastructure`, `shared`).

### Diagrama de Arquitectura

```mermaid
graph TD
    subgraph Frontend [Angular SPA - Puerto 4200]
        Router[Angular Router & LoginGuard]
        Comp[Componentes: Login, Clientes, Empleados, Productos, RegistrarVenta]
        Serv[Servicios: CommonService, ClienteService, EmpleadoService, ProductoService, VentaService]
    end

    subgraph Backend [Spring Boot 4.1 API - Puerto 8080]
        Aspect[GoldenSignalsAspect - AOP]
        Ctrl[infrastructure/entrypoints: REST Controllers + GlobalExceptionHandler]
        App[application/services: Casos de uso]
        Port[domain/ports: Interfaces de repositorio]
        Adapter[infrastructure/adapters/db: Adaptadores JPA]
    end

    subgraph Observability [Observabilidad]
        Actuator[Actuator / Prometheus / OTel]
    end

    subgraph Storage [Base de Datos]
        DB[(MySQL: bd_ventas)]
    end

    Router --> Comp
    Comp --> Serv
    Serv -- HTTP / JSON --> Ctrl
    Aspect -. intercepta .-> Ctrl
    Aspect --> Actuator
    Ctrl --> App
    App --> Port
    Adapter -. implementa .-> Port
    Adapter --> DB
```

---

## Requisitos Previos

*   **Java**: JDK `25`
*   **Node.js**: `>=24.15.0` requerido por Angular CLI `22.x` *(en entornos con Node `22.x`, los scripts de `web/package.json` incluyen temporalmente `tmp/fake-node-version.js`)*
*   **pnpm** (recomendado en `/web`) o **npm**
*   **Maven**: `3.9.x` (o el wrapper `./mvnw` / `mvnw.cmd` incluido)
*   **MySQL Server**: `8.x` o superior (puerto `3306`)

---

## Instalación Paso a Paso

### Paso 1: Configurar la Base de Datos
Crea el esquema en tu servidor MySQL:
```sql
CREATE DATABASE bd_ventas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Paso 2: Preparar el Backend
Verifica JDK 25 y compila el backend:
```bash
java -version
./mvnw clean install -DskipTests
```

### Paso 3: Instalar Dependencias del Frontend
```bash
cd web
pnpm install
```

---

## Configuración

La configuración del backend reside en [application.yml](file:///c:/Users/minaj/Work/GitHub/Apps/sistemasventasweb/src/main/resources/application.yml) y admite sobrescritura mediante variables de entorno:

| Propiedad | Variable de Entorno | Valor por Defecto (local) |
| :--- | :--- | :--- |
| `spring.datasource.url` | `DB_URL` | `jdbc:mysql://localhost:3306/bd_ventas?serverTimezone=UTC` |
| `spring.datasource.username` | `DB_USER` | `root` |
| `spring.datasource.password` | `DB_PASSWORD` | `barcelona` |
| `CDM.app.jwtExpirationMs` | `JWT_EXPIRATION_MS` | `86400000` (24 horas) |
| `CDM.app.jwtSecret` | `JWT_SECRET` | *(valor local de desarrollo)* |
| `logging.level.org.hibernate.orm.jdbc.bind` | — | `TRACE` |
| `management.otlp.tracing.endpoint` | — | `http://localhost:4318/v1/traces` |

> **Nota**: En entornos compartidos o producción, define siempre `DB_PASSWORD` y `JWT_SECRET` mediante variables de entorno.

---

## Ejecución del Proyecto

### Backend (Spring Boot)
Desde la raíz del repositorio:
```bash
./mvnw spring-boot:run
```
*   API REST: [http://localhost:8080](http://localhost:8080)
*   OpenAPI / Swagger UI: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
*   Actuator Health: [http://localhost:8080/actuator/health](http://localhost:8080/actuator/health)
*   Métricas Prometheus: [http://localhost:8080/actuator/prometheus](http://localhost:8080/actuator/prometheus)

### Frontend (Angular)
Desde `/web`:
```bash
pnpm start
```
*   Interfaz web: [http://localhost:4200](http://localhost:4200)

### Stack de Observabilidad (Opcional)
Para levantar Prometheus, Grafana y OpenTelemetry Collector:
```bash
docker compose up -d
```

---

## Ejemplo de Uso Rápido (Flujo de Negocio Completo)

1.  **Inicio de Sesión**: Navega a [http://localhost:4200/login](http://localhost:4200/login) e ingresa el usuario y DNI de un empleado registrado (p. ej. `user: emp01`, `dni: 44444444`). El frontend consulta `GET /api/empleados/validar/{user}/{dni}` y guarda la sesión en `sessionStorage`.
2.  **Registro de Venta**:
    *   En "Registrar Venta", busca un cliente por DNI (`GET /api/clientes/dni/{dni}`).
    *   Busca un producto con stock (`GET /api/productos/with-stock/{id}`) y agrégalo al carrito.
    *   Al generar la venta se ejecutan secuencialmente:
        1.  `GET /api/ventas/serie` para obtener el siguiente número de serie.
        2.  `POST /api/ventas/save` para registrar la cabecera.
        3.  `POST /api/detalle/save` para guardar cada detalle.
        4.  `GET /api/productos/actualizar/{idProducto}/{cantidad}` para descontar stock.

---

## Estructura del Proyecto

### Backend (Spring Boot 4.1 & Kotlin 2.4)
```text
sistemasventasweb/
├── src/
│   ├── main/
│   │   ├── kotlin/com/bykenyodarz/sistemasventasweb/
│   │   │   ├── application/services/       # Servicios y casos de uso
│   │   │   ├── aspect/                     # GoldenSignalsAspect (SRE AOP)
│   │   │   ├── config/                     # MetricsConfig (Micrometer)
│   │   │   ├── domain/
│   │   │   │   ├── model/                  # Modelos de dominio
│   │   │   │   └── ports/                  # Interfaces (puertos) de repositorio
│   │   │   ├── infrastructure/
│   │   │   │   ├── adapters/db/            # Entidades JPA, mappers y repositorios Spring Data
│   │   │   │   └── entrypoints/            # Controladores REST, DTOs y GlobalExceptionHandler
│   │   │   ├── shared/                     # Abstracciones genéricas (domain, application, entrypoints, infrastructure)
│   │   │   └── util/                       # GenerarSerie, SwaggerConfiguration
│   │   └── resources/
│   │       ├── application.yml             # Configuración de BD, logging, JWT y Actuator/OTel
│   │       └── static/                     # Recursos estáticos
│   └── test/
│       └── kotlin/                         # 99 pruebas unitarias (JUnit 5 & Mockito)
├── docker-compose.yml                      # Stack local de observabilidad
├── mvnw / mvnw.cmd                         # Maven Wrapper
└── pom.xml                                 # Dependencias, Kotlin, Surefire y plugins
```

### Frontend (Angular 22 & TypeScript)
```text
web/
├── src/
│   ├── app/
│   │   ├── core/
│   │   │   ├── models/                     # Interfaces y modelos TypeScript
│   │   │   └── services/                   # Servicios HTTP (CommonService genérico con DELETE /{id})
│   │   ├── guards/                         # LoginGuard
│   │   ├── pages/
│   │   │   ├── login/                      # Vista de login
│   │   │   └── resume/components/          # Clientes, Empleados, Productos, Home, RegistrarVenta
│   │   └── app.routes.ts                   # Enrutamiento raíz
│   └── __tests__/                          # 74 pruebas unitarias (Vitest 4)
├── angular.json
├── package.json
├── tsconfig.json
└── vitest.config.ts
```

---

## Ejecución de Tests

### Backend (99 pruebas - JUnit 5 & Mockito)
```bash
./mvnw test
```
*(En Windows PowerShell: `.\mvnw.cmd test`.)*

### Frontend (74 pruebas - Vitest 4)
Desde `/web`:
```bash
node -r ./tmp/fake-node-version.js node_modules/@angular/cli/bin/ng.js test --watch=false
```
*(Con Node `>=24.15.0`, también puedes ejecutar directamente `npx ng test --watch=false`.)*

---

## Troubleshooting

### 1. Error de conexión a MySQL (`Access denied` o `Connection refused`)
Verifica que MySQL esté corriendo en el puerto `3306` y que `DB_URL`, `DB_USER` y `DB_PASSWORD` (o los defaults de [application.yml](file:///c:/Users/minaj/Work/GitHub/Apps/sistemasventasweb/src/main/resources/application.yml)) coincidan con tu instancia.

### 2. Conflictos de versión de Node.js en `/web`
Angular CLI `22.x` requiere Node.js `>=24.15.0`. Si trabajas con Node `22.x`, usa los scripts de `package.json` (que cargan `tmp/fake-node-version.js`) hasta actualizar el runtime local.

### 3. Codificación de caracteres (tildes o "ñ")
Asegúrate de que el esquema use UTF-8:
```sql
ALTER DATABASE bd_ventas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

---

## Guía Rápida de Onboarding

1.  **Dominio y Puertos**: Empieza en `src/main/kotlin/com/bykenyodarz/sistemasventasweb/domain/` para entender las entidades de negocio y contratos de persistencia.
2.  **CRUD Genérico y REST**: Revisa `shared/entrypoints/AbstractGenericRestController.kt` (expone `/all`, `/{id}`, `/save`, `DELETE /{id}` y temporalmente `GET /delete/{id}` como `@Deprecated`) junto con `infrastructure/entrypoints/GlobalExceptionHandler.kt`.
3.  **Observabilidad**: Revisa `aspect/GoldenSignalsAspect.kt` y `config/MetricsConfig.kt` para ver cómo se registran las métricas Golden Signals en cada petición.
4.  **Servicios Frontend y Ventas**: Abre `web/src/app/core/services/common.service.ts` y luego `web/src/app/pages/resume/components/registrar-venta/registrar-venta.component.ts`.
5.  **Referencia de Endpoints**: Consulta [docs/API_GUIDE.md](file:///c:/Users/minaj/Work/GitHub/Apps/sistemasventasweb/docs/API_GUIDE.md) para ver ejemplos JSON y `curl` de cada ruta.

---

## Cómo Contribuir

1. Crea una rama nueva desde `main`: `git checkout -b feat/mi-mejora`.
2. Realiza cambios pequeños y claros, manteniendo la separación de capas hexagonales en backend y servicios genéricos en frontend.
3. Ejecuta las pruebas antes de subir tus cambios:
   * Backend: `./mvnw test`
   * Frontend: desde `/web`, `node -r ./tmp/fake-node-version.js node_modules/@angular/cli/bin/ng.js test --watch=false`
4. Abre un Pull Request explicando **qué** cambiaste y **por qué**.
