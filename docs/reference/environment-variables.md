# Variables de Entorno y Configuración

Configuración centralizada en `src/main/resources/application.yml` con soporte para variables de entorno.

| Variable | Propiedad en `application.yml` | Valor por defecto (local) | Obligatoria en Prod | Descripción |
| :--- | :--- | :--- | :--- | :--- |
| `DB_URL` | `spring.datasource.url` | `jdbc:mysql://localhost:3306/bd_ventas?serverTimezone=UTC` | Sí | Cadena de conexión JDBC a MySQL. |
| `DB_USER` | `spring.datasource.username` | `root` | Sí | Usuario de acceso a MySQL. |
| `DB_PASSWORD` | `spring.datasource.password` | `barcelona` | Sí | Contraseña de acceso a MySQL. |
| `JWT_EXPIRATION_MS` | `CDM.app.jwtExpirationMs` | `86400000` (24 h) | Opcional | Duración configurada para tokens JWT. |
| `JWT_SECRET` | `CDM.app.jwtSecret` | *(valor local)* | Sí (si se habilita JWT) | Clave secreta para firma de tokens JWT. |

## Otras propiedades relevantes
| Propiedad | Valor | Motivo |
| :--- | :--- | :--- |
| `spring.jpa.open-in-view` | `false` | Evita sesiones JPA abiertas durante la serialización HTTP. |
| `logging.level.org.hibernate.orm.jdbc.bind` | `TRACE` | Muestra valores vinculados en SQL (propiedad de Hibernate 6/7). |
| `management.endpoints.web.exposure.include` | `health, info, prometheus` | Expone salud y métricas para monitoreo. |
| `management.otlp.tracing.endpoint` | `http://localhost:4318/v1/traces` | Destino OTLP de OpenTelemetry Collector. |
| `management.tracing.sampling.probability` | `1.0` | Muestreo al 100% en entorno local de aprendizaje. |
