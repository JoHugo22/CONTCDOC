# Procesamiento de Eventos Asíncrono con Spring WebFlux

Proyecto académico para la asignatura **Programación Avanzada** de la Universidad de las Fuerzas Armadas ESPE.

## Tecnologías

- Java 21
- Spring Boot 4.1.0
- Spring WebFlux
- Project Reactor
- Maven
- Git y GitHub

## Ejecutar

```bash
./mvnw spring-boot:run
```

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

En otra terminal:

```bash
curl -N -H "Accept: text/event-stream" http://localhost:8080/api/reservations/stream
```

## Endpoint

`GET /api/reservations/stream`

El flujo se construye con cinco reservas en memoria, filtra las inválidas mediante un `Predicate`, registra cada elemento con un `Consumer`, aplica `defaultIfEmpty` y emite los resultados de forma progresiva como Server-Sent Events.
