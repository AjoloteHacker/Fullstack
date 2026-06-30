# Sistema de Reservas de Restaurante 🍽️

Este es un sistema distribuido de gestión y reservas para restaurantes, construido bajo una arquitectura de **Microservicios** robusta, independiente y escalable utilizando **Java Spring Boot**, **MySQL**, **Docker** y **Docker Compose**.

El proyecto está diseñado bajo el patrón arquitectónico **Controller-Service-Repository (CSR)**, aplicando las mejores prácticas de la industria en cuanto a validación de datos, manejo global de excepciones, persistencia aislada y registro de logs de auditoría.

---

## 🛠️ Arquitectura del Sistema

El sistema se compone de **10 microservicios independientes**, cada uno con su propia lógica de negocio y su propia base de datos dedicada (patrón *Database-per-Service*), comunicados a través de interfaces REST.

```
                    ┌─────────────────────────┐
                    │     Cliente / Postman   │
                    └────────────┬────────────┘
                                 │ HTTP REST
      ┌──────────────────────────┼──────────────────────────┐
      ▼                          ▼                          ▼
┌───────────┐              ┌───────────┐              ┌────────────┐
│msclientes │              │msreservas │              │msinventario│
│  (8081)   │              │  (8082)   │              │  (8090)    │
└─────┬─────┘              └─────┬─────┘              └─────┬──────┘
      │                          │                          │
      ▼ (MySQL:3307)             ▼ (MySQL:3308)             ▼ (MySQL:3316)
┌───────────┐              ┌───────────┐              ┌─────────────┐
│db_clientes│              │db_reservas│              │db_inventario│
└───────────┘              └───────────┘              └─────────────┘
```

### Características Técnicas Clave:
* **Patrón CSR (Controller-Service-Repository):** Separación limpia de responsabilidades (Capa de entrada, Lógica de negocio y Persistencia).
* **Manejo Global de Excepciones:** Respuestas HTTP estandarizadas en formato JSON estructurado ante fallos del negocio o validación (`GlobalExceptionHandler`).
* **Bean Validation (`@Valid`):** Validación estricta a nivel de entrada mediante anotaciones (`@NotNull`, `@NotBlank`, `@Min`, `@Max`, `@Email`, `@Pattern`).
* **Auditoría y Logs (SLF4J / Lombok):** Trazabilidad completa en consola de cada flujo y petición HTTP recibida (`@Slf4j`).
* **Dockerización Total:** Automatización del ambiente mediante Docker Compose con arranque secuencial condicionado (`depends_on` + `healthcheck`).

---

## 📋 Inventario de Microservicios

A continuación se detallan los puertos de red y bases de datos asignados a cada servicio para interactuar localmente:

| Microservicio | Puerto API | Puerto DB (Local) | BD MySQL | Descripción |
| :--- | :---: | :---: | :--- | :--- |
| **`msclientes`** | `8081` | `3307` | `db_clientes` | Registro, perfiles y datos de contacto de clientes. |
| **`msreservas`** | `8082` | `3308` | `db_reservas` | Creación y administración de reservas con validación de fechas futuras. |
| **`msmesas`** | `8083` | `3309` | `db_mesas` | Control de mesas físicas, ubicación, capacidad y estados. |
| **`msmenu`** | `8084` | `3310` | `db_menu` | Carta/Menú digital del restaurante (platos, categorías y precios). |
| **`mspedidos`** | `8085` | `3311` | `db_pedidos` | Comandas tomadas a las mesas enlazadas a reservas y platos. |
| **`msempleados`** | `8086` | `3312` | `db_empleados` | Control de personal, roles, cargos y datos de contacto. |
| **`mspagos`** | `8087` | `3313` | `db_pagos` | Procesamiento de pagos, control de transacciones y estados. |
| **`msnotificaciones`** | `8088` | `3314` | `db_notificaciones` | Disparadores y envíos de notificaciones por email/SMS a clientes. |
| **`msreportes`** | `8089` | `3315` | `db_reportes` | Estadísticas generales y reportes financieros o de consumo. |
| **`msinventario`** | `8090` | `3316` | `db_inventario` | Control de stock de insumos físicos con alerta de stock mínimo. |

---

## 🚀 Cómo Iniciar el Proyecto

### Requisitos Previos:
* [Docker Desktop](https://www.docker.com/products/docker-desktop/) instalado y en ejecución.
* [Maven](https://maven.apache.org/) y [Java 17+](https://adoptium.net/es/) (solo si deseas compilar de manera manual sin Docker).

### Paso 1: Compilar y Construir las Imágenes Docker
Desde la raíz del proyecto, ejecuta el siguiente comando para compilar el código de todos los módulos mediante Maven e inicializar las imágenes:
```bash
docker-compose build --no-cache
```

### Paso 2: Levantar todos los Servicios y Bases de Datos
Para encender el clúster completo de contenedores en segundo plano:
```bash
docker-compose up -d
```
*Esto iniciará las 10 instancias de bases de datos, aplicará el script `init.sql` (creación de tablas/esquemas) y posteriormente arrancará los 10 microservicios de forma ordenada.*

### Paso 3: Monitorear Logs de un Servicio Específico
Si deseas ver lo que ocurre en tiempo real dentro del microservicio de Inventario u otro en particular:
```bash
docker-compose logs -f ms-inventario
```

### Paso 4: Detener y Limpiar el Entorno
Para apagar todos los contenedores y remover las redes internas creadas:
```bash
docker-compose down
```

---

## 🗄️ Conexión a Bases de Datos (HeidiSQL / DBeaver)

Para inspeccionar las tablas y datos que se generan en tiempo real:

1. Abre tu gestor de base de datos preferido (HeidiSQL, DBeaver, MySQL Workbench).
2. Crea una nueva conexión con los siguientes datos comunes:
   * **Host:** `127.0.0.1` (o `localhost`)
   * **Usuario:** `root`
   * **Contraseña:** `root`
3. Asigna el **Puerto Local** correspondiente de la tabla de arriba según la base de datos que desees inspeccionar (ej: puerto `3316` para ver `db_inventario`).

---

## ✉️ Plantillas JSON para Pruebas (Postman)

A continuación tienes ejemplos listos para copiar y pegar en el cuerpo (`Body` -> `raw` -> `JSON`) de tus solicitudes en Postman:

### Crear Cliente (`POST http://localhost:8081/api/v1/clientes`)
```json
{
  "nombre": "Joaquin",
  "apellido": "Oyarzun",
  "email": "joaquin.oyarzun@example.com",
  "telefono": "+56912345678"
}
```

### Crear Reserva (`POST http://localhost:8082/api/v1/reservas`)
```json
{
  "idCliente": 1,
  "idMesa": 4,
  "fechaReserva": "2026-06-20",
  "horaInicio": "13:00:00",
  "horaFin": "15:00:00",
  "cantidadPersonas": 4,
  "observaciones": "Mesa cerca de la ventana"
}
```

### Crear Insumo en Inventario (`POST http://localhost:8090/api/v1/inventario`)
```json
{
  "nombre": "Papas Fritas",
  "descripcion": "Papas prefritas congeladas en bastón",
  "cantidad": 100,
  "unidad": "kg",
  "stockMinimo": 20
}
```

### Modificar Ítem de Inventario Completo (`PUT http://localhost:8090/api/v1/inventario/1`)
```json
{
  "nombre": "Papas Fritas Premium",
  "descripcion": "Papas artesanales cortadas a mano",
  "cantidad": 80,
  "unidad": "kg",
  "stockMinimo": 25
}
```

### Ajustar Stock de Inventario Parcial (`PATCH http://localhost:8090/api/v1/inventario/1/cantidad?cantidad=-10`)
*Nota: Este endpoint de PATCH no requiere cuerpo JSON en el body, la cantidad a sumar/restar se envía directamente en la URL como Query Parameter.*

---

## 🔀 Estrategia de Branching (GitHub Flow)

Para mantener la estabilidad del código en producción y coordinar el desarrollo del equipo, se sigue la estrategia **GitHub Flow**:

1. **Crear una rama a partir de `main`**: Cada nueva característica, corrección o tarea debe desarrollarse en su propia rama con un nombre descriptivo.
   ```bash
   git checkout -b feature/agregar-api-gateway
   ```
2. **Realizar Commits descriptivos**: Realizar commits con mensajes claros explicando qué se cambió.
   ```bash
   git commit -m "feat: implementar api-gateway con Spring Cloud Gateway"
   ```
3. **Subir la rama al repositorio remoto**:
   ```bash
   git push origin feature/agregar-api-gateway
   ```
4. **Abrir un Pull Request (PR)**: Abrir un PR en GitHub contra la rama `main` para discutir cambios y realizar code reviews.
5. **Verificar Pruebas e Integración**: Asegurarse de que el pipeline de CI pase y que el porcentaje de cobertura de JaCoCo sea óptimo.
6. **Merge a `main`**: Una vez aprobado, el PR se fusiona a `main` y la rama de la característica se elimina del repositorio remoto.

---

## 🚀 API Gateway y Pruebas Postman

El sistema ahora cuenta con un **API Gateway** centralizado en el puerto **`8080`**. Puedes enrutar todas tus peticiones a través de este único punto de acceso.

* **Colección de Postman**: Se incluye una colección lista para importar en [postman/SistemaReservas.postman_collection.json](file:///c:/Users/joaxo/Downloads/Fullstack_2/SistemaReservas_Final/SistemaReservas/postman/SistemaReservas.postman_collection.json). Esta colección utiliza la variable `{{gateway_url}}` (por defecto `http://localhost:8080`) para enviar peticiones enrutadas de manera transparente hacia cada microservicio.