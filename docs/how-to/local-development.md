# Guía Práctica: Desarrollo Local

Recetas rápidas para trabajar día a día con `sistemasventasweb`.

## Usar variables de entorno en lugar de editar `application.yml`
El backend lee automáticamente estas variables con valores por defecto locales:

```powershell
# PowerShell
$env:DB_URL="jdbc:mysql://localhost:3306/bd_ventas?serverTimezone=UTC"
$env:DB_USER="root"
$env:DB_PASSWORD="tu_password"
.\mvnw.cmd spring-boot:run
```

```bash
# Linux / macOS
DB_PASSWORD="tu_password" ./mvnw spring-boot:run
```

## Levantar el stack local de observabilidad (opcional)
Para visualizar métricas Golden Signals y trazas en Prometheus/Grafana/OpenTelemetry:
```bash
docker compose up -d
```
Para detenerlo:
```bash
docker compose down
```

## Consultar métricas en crudo
Con el backend levantado:
```bash
curl http://localhost:8080/actuator/prometheus | grep http_requests_
```

## Agregar un nuevo endpoint REST
1. Define el método en el puerto correspondiente (`domain/ports/`).
2. Impleméntalo en el adaptador (`infrastructure/adapters/db/`).
3. Expón la lógica en `application/services/`.
4. Añade el método HTTP en `infrastructure/entrypoints/` (el `GoldenSignalsAspect` lo medirá automáticamente).
5. Añade su test unitario en `src/test/kotlin/`.
