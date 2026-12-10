# Manual de usuario de GitHub – MediSync S.A.C.

Este manual explica cómo gestionar el proyecto **medisync-web** en GitHub: dónde está cada elemento (ruta de gestión) y cómo realizar las tareas habituales del equipo.

## 1. Ruta de gestión del repositorio

| Ruta en GitHub | Contenido | Uso |
|---|---|---|
| Repositorio `medisync-web` | Repositorio central del sistema | Punto de partida de todo el trabajo |
| **Code** → ramas `main`, `develop`, `qa` y `feature/*` | Código fuente de cada rama | Clonar, revisar y comparar versiones |
| `.github/workflows/` | `ci.yml`, `cd-qa.yml`, `cd-prod.yml`, `rollback.yml` | Consultar o modificar los scripts de CI/CD |
| `src/` y `test/` | Código del módulo de triaje y sus pruebas | Desarrollar y probar |
| **Issues** | Actividades #1 a #18 con su checklist | Crear y asignar actividades |
| **Projects** → `MEDISYNC_VERSIONES` | Tablero Kanban del proyecto | Seguir el estado de cada actividad |
| **Pull requests** | Solicitudes de integración entre ramas | Revisar, aprobar y fusionar cambios |
| **Actions** | Historial de ejecuciones de CI, CD y rollback | Verificar resultados y ejecutar el rollback |
| **Code → Releases** | Versiones v1.1.0, v1.2.0 y v2.0.0 con su `.jar` | Descargar la versión publicada |
| **Settings → Branches** | Reglas de protección de `main` y `develop` | Administrar (líder del proyecto) |
| **Settings → Environments** | Entornos `qa` y `production` y sus revisores | Administrar (líder del proyecto) |

## 2. Ramas y entornos

| Rama | Entorno | Workflow |
|---|---|---|
| `feature/*` | Local | `ci.yml` |
| `develop` | Desarrollo | `ci.yml` |
| `qa` | QA | `cd-qa.yml` |
| `main` (tag `vX.Y.Z`) | Producción | `cd-prod.yml` |

## 3. Procedimientos habituales

### 3.1 Registrar una actividad
1. Ir a **Issues → New issue**.
2. Escribir el título, la descripción y el checklist; asignar etiquetas y el sprint (milestone).
3. Agregar el issue al proyecto `MEDISYNC_VERSIONES`.

### 3.2 Actualizar el estado
En **Projects → MEDISYNC_VERSIONES**, arrastrar la tarjeta entre las columnas To Do, In Progress, Code Review y Done según el avance.

### 3.3 Trabajar un cambio
```bash
git checkout develop
git pull
git checkout -b feature/nombre-del-cambio
# ... realizar cambios ...
git add .
git commit -m "feat: descripcion del cambio"
git push origin feature/nombre-del-cambio
```

### 3.4 Solicitar la integración (Pull Request)
1. **Pull requests → New pull request**: base `develop`, compare `feature/nombre-del-cambio`.
2. Completar la descripción y esperar que el CI (`ci.yml`) termine en verde en Java 17 y 21.
3. Obtener al menos una aprobación de otro integrante.
4. Usar **Merge pull request**.

### 3.5 Pasar a QA
Abrir y fusionar un Pull Request de `develop` hacia `qa`. Se ejecuta `cd-qa.yml`. El paquete se descarga desde **Actions → ejecución → Artifacts**.

### 3.6 Publicar en Producción
```bash
git checkout main
git pull
git tag v2.0.0
git push origin v2.0.0
```
1. Se ejecuta `cd-prod.yml`; aprobar el entorno `production` en **Review deployments**.
2. Verificar el release en **Releases**.

### 3.7 Volver a una versión estable (rollback)
1. **Actions → Rollback - Volver a una version estable → Run workflow**.
2. Escribir el tag de la versión estable (por ejemplo `v1.2.0`) y confirmar.
3. Descargar el paquete generado.

### 3.8 Consultar el historial
- **Code → Commits**: cambios realizados.
- **Actions**: ejecuciones de CI/CD.
- **Releases**: versiones publicadas.

## 4. Reglas de uso del repositorio
- No se hace push directo a `main` ni a `develop`: todo cambio entra mediante Pull Request revisado por otro integrante.
- Los commits usan el formato `tipo: descripción` (`feat`, `fix`, `docs`, `refactor`, `test`).
- Las ramas se nombran `feature/`, `bugfix/` o `hotfix/` seguidas del tema.
- Las versiones se identifican con tags `vX.Y.Z` (versionado semántico).
- El rollback solo se ejecuta con un tag de versión existente y probada.
- Todo trabajo se registra como issue y se mueve en el tablero hasta Done.
