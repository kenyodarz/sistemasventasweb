# Guía Práctica: Pruebas y Publicación de Documentación

## Ejecutar pruebas del Backend (99 tests — JUnit 5 & Mockito)
```bash
./mvnw test
```
*(En Windows PowerShell: `.\mvnw.cmd test`.)*

Para verificar solo compilación de código y pruebas (útil tras cambios rápidos de documentación inline):
```bash
./mvnw test-compile -q
```

## Ejecutar pruebas del Frontend (74 tests — Vitest 4)
Desde `/web`, ejecuta siempre las pruebas a través de Angular CLI para resolver los alias de `tsconfig.json`:
```bash
node -r ./tmp/fake-node-version.js node_modules/@angular/cli/bin/ng.js test --watch=false
```
*(Con Node `>=24.15.0`, puedes ejecutar directamente `npx ng test --watch=false`.)*

## Publicar y previsualizar el portal de documentación (GitHub Pages)
El repositorio incluye doble configuración MkDocs:
*   **GitHub Pages**: `mkdocs.gh-pages.yml` + workflow `.github/workflows/docs-pages.yml`.
*   **Backstage TechDocs**: `mkdocs.yml`.

Para previsualizar en local (requiere `pip install mkdocs-material`):
```bash
mkdocs serve -f mkdocs.gh-pages.yml
```
Para compilar el sitio estático:
```bash
mkdocs build -f mkdocs.gh-pages.yml --site-dir site
```
