# 🎟️ Boletería Central API

API REST para la cartelera de eventos de **Boletería Central**: publicar conciertos, obras y funciones, vender boletas con control de aforo y validarlas en la entrada.

Está construida con Spring Boot y PostgreSQL, organizada por capas y documentada con Swagger.

> **Estado:** funcional, **sin seguridad**. Cualquiera puede crear eventos, comprar a nombre de otra persona o validar boletas. Agregar autenticación y roles es el siguiente paso del proyecto.

---

## Tabla de contenido

1. [Tecnologías](#tecnologías)
2. [Requisitos](#requisitos)
3. [Cómo ejecutarla](#cómo-ejecutarla)
4. [Endpoints](#endpoints)
5. [Reglas del negocio](#reglas-del-negocio)
6. [Errores](#errores)
7. [Estructura del proyecto](#estructura-del-proyecto)
8. [Decisiones de diseño](#decisiones-de-diseño)
9. [Probar con Swagger: un recorrido](#probar-con-swagger-un-recorrido)

---

## Tecnologías

| Tecnología | Versión | Para qué |
|---|---|---|
| Java | 17 | Lenguaje |
| Spring Boot | 4.2.0 | Framework (web, datos, validación) |
| Spring Data JPA + Hibernate | la de Spring Boot | Acceso a la base de datos |
| PostgreSQL | 14 o superior | Base de datos |
| Jakarta Bean Validation | la de Spring Boot | Reglas sobre los datos de entrada |
| springdoc-openapi | 3.2.0 | Swagger UI y documentación de la API |
| Maven (wrapper incluido) | 3.9 | Compilación y dependencias |

---

## Requisitos

- **JDK 17** o superior (el proyecto compila para Java 17).
- **PostgreSQL** corriendo en `localhost:5432`.
- Un IDE: IntelliJ IDEA (recomendado) o VS Code con el *Extension Pack for Java*.

No necesitas instalar Maven: el proyecto trae `mvnw` (Mac y Linux) y `mvnw.cmd` (Windows).

---

## Cómo ejecutarla

### 1. Crea la base de datos

En pgAdmin (o en `psql`):

```sql
CREATE DATABASE boleteria;
```

Las tablas no se crean a mano: Hibernate las crea al arrancar (`spring.jpa.hibernate.ddl-auto=update`).

### 2. Revisa la conexión

En `src/main/resources/application.properties`, cambia la contraseña si la tuya no es `postgres`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/boleteria
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### 3. Arranca

- **IntelliJ:** abre `BoleteriaApiApplication` y dale ▶️ **Run**.
- **Terminal:**

```bash
./mvnw spring-boot:run        # Mac y Linux
mvnw.cmd spring-boot:run      # Windows
```

Sabrás que arrancó cuando la consola diga `Started BoleteriaApiApplication`.

### 4. Abre Swagger

👉 **http://localhost:8080/swagger-ui.html**

Desde ahí puedes probar todos los endpoints sin instalar nada más.

---

## Endpoints

### Eventos · `/api/eventos`

| Método | Ruta | Qué hace | Respuesta |
|---|---|---|---|
| `GET` | `/api/eventos` | Lista los eventos, del más próximo al más lejano | `200` |
| `GET` | `/api/eventos/{id}` | Un evento, con las boletas disponibles | `200` · `404` |
| `POST` | `/api/eventos` | Crea un evento | `201` · `400` |
| `PUT` | `/api/eventos/{id}` | Cambia un evento | `200` · `400` · `404` |
| `DELETE` | `/api/eventos/{id}` | Elimina un evento sin boletas vendidas | `204` · `400` · `404` |

Cuerpo para crear o cambiar un evento:

```json
{
  "nombre": "Concierto de Rock al Parque",
  "descripcion": "Tres bandas locales en tarima abierta",
  "lugar": "Parque Simón Bolívar",
  "fecha": "2027-03-20T18:00:00",
  "precio": 45000,
  "aforo": 300
}
```

Respuesta (`disponibles` se calcula: aforo menos boletas vendidas):

```json
{
  "id": 1,
  "nombre": "Concierto de Rock al Parque",
  "descripcion": "Tres bandas locales en tarima abierta",
  "lugar": "Parque Simón Bolívar",
  "fecha": "2027-03-20T18:00:00",
  "precio": 45000,
  "aforo": 300,
  "disponibles": 300
}
```

### Boletas · `/api/boletas`

| Método | Ruta | Qué hace | Respuesta |
|---|---|---|---|
| `POST` | `/api/boletas` | Compra una boleta | `201` · `400` |
| `GET` | `/api/boletas?correo=…` | Lista las boletas compradas con ese correo | `200` |
| `POST` | `/api/boletas/{codigo}/validar` | Marca la boleta como usada en la entrada | `200` · `400` · `404` |

Cuerpo para comprar:

```json
{
  "eventoId": 1,
  "correoComprador": "laura@correo.co"
}
```

Respuesta:

```json
{
  "codigo": "00afbf71-8224-4110-b662-a8dcb1d94eff",
  "eventoId": 1,
  "evento": "Concierto de Rock al Parque",
  "lugar": "Parque Simón Bolívar",
  "fechaEvento": "2027-03-20T18:00:00",
  "correoComprador": "laura@correo.co",
  "fechaCompra": "2026-12-03T14:42:57",
  "usada": false
}
```

El `codigo` es lo que se presenta en la entrada (por ejemplo, como código QR).

---

## Reglas del negocio

**Eventos**

- Nombre, lugar y fecha son obligatorios; el nombre tiene máximo 80 caracteres y la descripción, 500.
- La fecha debe ser futura.
- El precio puede ser `0` (evento gratuito), pero no negativo.
- El aforo debe ser mayor que cero, y al cambiar un evento no puede quedar por debajo de las boletas ya vendidas.
- Un evento con boletas vendidas no se puede eliminar.

**Boletas**

- Solo se compra para un evento que existe y que no ha pasado.
- No se venden más boletas que el aforo.
- Cada boleta tiene un código único.
- Una boleta se valida una sola vez.

---

## Errores

Todos los errores tienen la misma forma:

```json
{
  "status": 400,
  "mensaje": "Hay datos inválidos en la solicitud",
  "campos": {
    "aforo": "El aforo debe ser mayor que cero",
    "fecha": "La fecha debe ser futura"
  }
}
```

| Código | Cuándo |
|---|---|
| `400` | Datos inválidos (`campos` dice cuáles), JSON mal escrito, un valor con el tipo equivocado en la URL o una regla del negocio que no se cumple |
| `404` | Lo que pide la URL no existe (un evento o una boleta) |

---

## Estructura del proyecto

```text
src/main/java/co/boleteriacentral/boleteria_api/
├── BoleteriaApiApplication.java   ← punto de arranque
├── config/
│   └── OpenApiConfig.java         ← título y descripción de Swagger
├── controller/                    ← reciben HTTP y responden; no tienen reglas del negocio
│   ├── EventoController.java
│   └── BoletaController.java
├── dto/                           ← lo que entra y lo que sale (records)
│   ├── EventoRequest.java · EventoResponse.java
│   ├── CompraRequest.java · BoletaResponse.java
│   └── ErrorResponse.java
├── exception/                     ← excepciones propias y un manejador global
│   ├── RecursoNoEncontradoException.java   → 404
│   ├── ReglaDeNegocioException.java        → 400
│   └── ManejadorDeErrores.java
├── model/                         ← entidades JPA (tablas)
│   ├── Evento.java
│   └── Boleta.java
├── repository/                    ← acceso a datos (Spring Data JPA)
│   ├── EventoRepository.java
│   └── BoletaRepository.java
└── service/                       ← reglas del negocio
    ├── EventoService.java
    └── BoletaService.java
```

El recorrido de una petición siempre es el mismo:

```text
HTTP → Controller → Service → Repository → PostgreSQL
              ↑ DTO de entrada (validado con @Valid)
              ↓ DTO de salida
```

---

## Decisiones de diseño

- **Las entidades nunca salen de la API.** Los controladores reciben y devuelven `record` (`EventoRequest`, `EventoResponse`…). Así la base de datos puede cambiar sin romper a quien usa la API, y no se expone nada que no deba verse.
- **Las reglas del negocio viven en los servicios.** El controlador solo traduce HTTP; si mañana la API también se usa desde otro lado, las reglas no se duplican.
- **Validación en dos niveles.** Las anotaciones del DTO revisan la forma de los datos (vacío, negativo, en el pasado). El servicio revisa lo que depende de la base (aforo, boletas vendidas, boleta ya usada).
- **Un solo manejador de errores.** Ningún controlador tiene `try/catch`: las excepciones viajan hasta `ManejadorDeErrores`, que arma la respuesta con el mismo formato.
- **Inyección por constructor.** Todas las dependencias son `final` y llegan por el constructor.
- **`disponibles` no se guarda: se calcula.** Contar las boletas vendidas evita tener dos datos que se puedan contradecir.
- **El código de la boleta es un UUID.** Es imposible de adivinar, a diferencia de un número consecutivo.

---

## Probar con Swagger: un recorrido

1. `POST /api/eventos` con el ejemplo de arriba, pero con `"aforo": 2`.
2. `POST /api/boletas` dos veces con `"eventoId": 1` y dos correos distintos → `201` las dos.
3. Una tercera compra → `400` "No quedan boletas para Concierto de Rock al Parque".
4. `GET /api/eventos/1` → `"disponibles": 0`.
5. Copia el `codigo` de una boleta y haz `POST /api/boletas/{codigo}/validar` → `200` con `"usada": true`. Repite → `400` "ya se usó".
6. `DELETE /api/eventos/1` → `400`: ya tiene boletas vendidas.

### ⚠️ Lo que todavía está abierto

Haz estas pruebas y fíjate en el problema:

- `POST /api/eventos` y `DELETE /api/eventos/{id}`: **cualquiera** maneja la cartelera.
- `POST /api/boletas` con el correo de otra persona: la boleta queda **a su nombre**.
- `GET /api/boletas?correo=…` con el correo de otra persona: ves **sus** boletas.
- `POST /api/boletas/{codigo}/validar`: **cualquiera** puede marcar una boleta como usada.

La API no sabe quién le está hablando. Resolver eso es el siguiente paso.
