# Instrucciones para publicar el repositorio en GitHub

1. Crear en GitHub un repositorio público vacío llamado `reservations-webflux`.
2. Abrir una terminal dentro de la carpeta del proyecto.
3. Ejecutar, reemplazando `TU_USUARIO`:

```bash
git remote add origin https://github.com/TU_USUARIO/reservations-webflux.git
git push -u origin main
git push origin --all
```

4. Verificar en GitHub que estén visibles estas ramas:
   - `main`
   - `feature/modelo-inmutable`
   - `feature/logica-funcional`
   - `feature/api-reactiva`
5. En la pestaña **Actions**, comprobar que el flujo de integración continua termine correctamente.

## Prueba requerida con curl

Terminal 1:

```bash
mvn spring-boot:run
```

Terminal 2:

```bash
curl -N -H "Accept: text/event-stream" http://localhost:8080/api/reservations/stream
```

En Windows PowerShell se recomienda escribir `curl.exe` para evitar el alias de `Invoke-WebRequest`:

```powershell
curl.exe -N -H "Accept: text/event-stream" http://localhost:8080/api/reservations/stream
```

La respuesta esperada contiene únicamente `RES-001`, `RES-003` y `RES-005`, porque las reservas `RES-002` y `RES-004` son inválidas.
