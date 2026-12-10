# medisync-web

Proyecto final – Herramientas de Desarrollo (UTP, sección 45330).
Propuesta de implementación de un sistema de control de versiones con GitHub para MediSync S.A.C., con CI/CD en GitHub Actions.

Manual de usuario de GitHub: [docs/MANUAL_USUARIO_GITHUB.md](docs/MANUAL_USUARIO_GITHUB.md)

## Estructura
- `src/` – módulo de triaje (promedio de presión sistólica)
- `test/` – pruebas automatizadas
- `.github/workflows/` – `ci.yml`, `cd-qa.yml`, `cd-prod.yml`, `rollback.yml`

## Ramas y entornos
| Rama | Entorno | Workflow |
|---|---|---|
| feature/* | Local | ci.yml |
| develop | Desarrollo | ci.yml |
| qa | QA | cd-qa.yml |
| main (tag vX.Y.Z) | Producción | cd-prod.yml |

`rollback.yml` se ejecuta manualmente indicando el tag estable al que se desea volver.

## Ejecutar
```
mkdir -p out out-test
javac -d out src/*.java
javac -cp out -d out-test test/*.java
java -ea -cp out:out-test TriajeTest
java -cp out Main
```

## Integrantes
Garcia Alvarez Diego Antonio · Nolasco Rodriguez Jesua Emanuel · Pagan Garcia Karla Nataniel · Vicuña Vega Carlos Eduardo


