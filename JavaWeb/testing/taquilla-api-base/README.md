# 🎟️ Taquilla API

API REST para **vender boletas de eventos** con reglas de negocio claras: máximo de boletas por compra, control de aforo, cargo por servicio y cobro con una pasarela de pagos.

Es un proyecto pequeño, pensado para aprender a **probar** una API con Spring Boot: no usa base de datos ni seguridad, así que corre en cualquier computador sin configurar nada.

> **Estado:** funcional. Trae una sola prueba (la del Initializr). En la clase de Testing se le agregan pruebas con JUnit, Mockito y `@WebMvcTest`.

---

## Tecnologías

| Tecnología | Versión | Para qué |
|---|---|---|
| Java | 17 | Lenguaje |
| Spring Boot | 4.2.0 | Web, validación y pruebas |
| Jakarta Bean Validation | la de Spring Boot | Reglas sobre los datos de entrada |
| springdoc-openapi | 3.2.0 | Swagger UI |
| JUnit | 6 (API Jupiter) | Pruebas unitarias |
| Mockito | 5 | Mocks de las dependencias |
| Maven (wrapper incluido) | 3.9 | Compilación y dependencias |

## Requisitos

- **JDK 17** o superior.
- IntelliJ IDEA (recomendado) o VS Code con el *Extension Pack for Java*.

No necesitas instalar Maven ni una base de datos: el proyecto trae `mvnw` (Mac y Linux) y `mvnw.cmd` (Windows), y los datos viven en memoria.

## Cómo ejecutarla

Desde la carpeta del proyecto:

```bash
./mvnw spring-boot:run        # Mac y Linux
.\mvnw spring-boot:run        # Windows (PowerShell)
```

O con el botón ▶ de `TaquillaApiApplication` en IntelliJ. La API queda en `http://localhost:8080` y Swagger en `http://localhost:8080/swagger-ui.html`.

## Cómo correr las pruebas

```bash
./mvnw test                   # todas las pruebas
./mvnw test -Dtest=EventoTest # solo una clase de prueba
```

La primera vez Maven descarga JUnit, Mockito y Spring Test, y tarda un poco más.

## Endpoint

### `POST /api/compras`

Compra boletas para un evento.

```json
{ "eventoId": 1, "cantidad": 2 }
```

**201 Created**

```json
{ "eventoId": 1, "evento": "Concierto Andino", "cantidad": 2, "total": 220000 }
```

## Eventos precargados

Se cargan al arrancar y se reinician cada vez que se reinicia la app.

| id | Evento | Precio | Aforo | Vendidas |
|---|---|---|---|---|
| 1 | Concierto Andino | $100.000 | 500 | 0 |
| 2 | Stand-up Comedy Night | $60.000 | 120 | 118 |
| 3 | Festival de Jazz | $250.000 | 300 | 0 |

## Reglas del negocio

1. Se pueden comprar **máximo 6 boletas** por compra.
2. El evento debe existir.
3. No se puede vender más boletas de las que quedan (aforo − vendidas).
4. El total es `precio × cantidad` más un **10 % de cargo por servicio**.
5. Primero se cobra; **solo si el pago se aprueba** se descuentan los cupos y se guarda la venta.

La pasarela de pagos es simulada (`PasarelaPagoSimulada`): imprime el cobro en consola y **rechaza cobros de más de $1.000.000**, para poder probar un pago rechazado.

## Errores

Todos los errores responden con el mismo formato:

```json
{ "status": 400, "mensaje": "Solo quedan 2 boletas para Stand-up Comedy Night", "campos": {} }
```

| Situación | Código | Mensaje |
|---|---|---|
| `cantidad` menor que 1 | 400 | `Hay datos inválidos en la solicitud` (con el campo en `campos`) |
| Más de 6 boletas | 400 | `Máximo 6 boletas por compra` |
| Sin cupo suficiente | 400 | `Solo quedan N boletas para …` |
| Pago rechazado | 400 | `El pago fue rechazado` |
| El evento no existe | 404 | `No existe el evento con id …` |

## Estructura del proyecto

```text
src/main/java/co/taquilla/taquilla_api/
├── TaquillaApiApplication.java
├── controller/   CompraController        → recibe HTTP y valida con @Valid
├── dto/          CompraRequest, CompraResponse, ErrorResponse (records)
├── exception/    ManejadorDeErrores y las excepciones del negocio
├── model/        Evento                  → calcula total y cupos
├── pagos/        PasarelaPago (interfaz) y PasarelaPagoSimulada
├── repository/   EventoRepository (interfaz) y EventoRepositoryEnMemoria
└── service/      CompraService           → aplica las reglas de la compra
```

## Decisiones de diseño

- **Interfaces para lo externo.** `CompraService` recibe un `EventoRepository` y una `PasarelaPago` por su constructor. Por eso, en las pruebas, se pueden reemplazar por mocks sin tocar el service.
- **Reglas en el modelo y en el service.** El cálculo del total y de los cupos vive en `Evento` (se prueba con JUnit puro); la coordinación de la compra vive en `CompraService` (se prueba con Mockito).
- **Sin base de datos.** Los eventos viven en un `HashMap` para que el proyecto corra en cualquier máquina. En un proyecto real, `EventoRepository` sería un `JpaRepository`.

---

© 2026 Ana Alvarado · Educadora Tech & Desarrolladora Full Stack · Todos los derechos reservados · linkedin.com/in/ana-alvarado-instructora-full-stack
