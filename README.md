# Sistema de Reservas de Restaurante

Este es un sistema distribuido de gestion y reservas para restaurantes, construido bajo una arquitectura de Microservicios independiente y escalable utilizando Java Spring Boot, MySQL, Docker, Docker Compose y Flyway para la migracion de bases de datos.

El proyecto esta disenado bajo el patron arquitectonico Controller-Service-Repository (CSR), aplicando las mejores practicas de la industria en cuanto a validacion de datos, manejo global de excepciones, persistencia aislada, migraciones de base de datos automatizadas y registro de logs de auditoria.

---

## Arquitectura del Sistema

El sistema se compone de 10 microservicios independientes y un API Gateway como punto unico de entrada. Cada microservicio cuenta con su propia logica de negocio y su propia base de datos dedicada (patron Database-per-Service), comunicados a traves de interfaces REST.

```
                    ┌─────────────────────────┐
                    │     Cliente / Postman   │
                    └────────────┬────────────┘
                                 │ HTTP REST (Puerto 8080)
       ┌─────────────────────────┼──────────────────────────┐
       ▼                         ▼                          ▼
 ┌───────────┐             ┌───────────┐              ┌────────────┐
 │msclientes │             │msreservas │              │msinventario│
 │  (8081)   │             │  (8082)   │              │  (8090)    │
 └─────┬─────┘             └─────┬─────┘              └─────┬──────┘
       │                         │                          │
       ▼ (MySQL:3307)            ▼ (MySQL:3308)             ▼ (MySQL:3316)
 ┌───────────┐             ┌───────────┐              ┌─────────────┐
 │db_clientes│             │db_reservas│              │db_inventario│
 └───────────┘             └───────────┘              └─────────────┘
```

### Caracteristicas Tecnicas Clave

* Patron CSR (Controller-Service-Repository): Separacion limpia de responsabilidades (Capa de entrada, Logica de negocio y Persistencia).
* Manejo Global de Excepciones: Respuestas HTTP estandarizadas en formato JSON estructurado ante fallos de negocio o de validacion (mediante GlobalExceptionHandler).
* Bean Validation (@Valid): Validacion estricta a nivel de entrada mediante anotaciones de Jakarta Validation (@NotNull, @NotBlank, @Min, @Max, @Email, @Pattern).
* Auditoria y Logs (SLF4J / Lombok): Trazabilidad completa en consola de cada flujo y peticion HTTP recibida utilizando la anotacion @Slf4j.
* Migraciones de Base de Datos Automaticas: Cada microservicio gestiona el ciclo de vida de su esquema de base de datos a traves de Flyway de forma automatica al iniciar.
* Dockerizacion Total: Automatizacion del ambiente local mediante Docker Compose con arranque secuencial condicionado (depends_on y healthcheck).
* Soporte para Compilacion Nativa: Configuracion optimizada para GraalVM Native Image, permitiendo generar binarios nativos ligeros y rapidos.

---

## Tecnologias y Dependencias Principales

El proyecto utiliza las siguientes tecnologias en su pila de desarrollo:

* Lenguaje y Runtime: Java 17 (Eclipse Temurin)
* Framework Base: Spring Boot 3.2.0
* Enrutamiento Centralizado: Spring Cloud Gateway 2023.0.0
* Persistencia y ORM: Spring Data JPA (Hibernate)
* Base de Datos Relacional: MySQL 8.0
* Control de Versiones de Base de Datos: Flyway (flyway-core y flyway-mysql)
* Documentacion de API: OpenAPI 3 / Swagger UI (springdoc-openapi-starter-webmvc-ui)
* Pruebas y Cobertura: Spring Boot Starter Test y Jacoco Maven Plugin
* Utilidades y Compilacion: Project Lombok, Maven 3.9.6 y GraalVM Native Build Tools

---

## Inventario de Microservicios y Esquemas de Base de Datos

A continuacion se detallan los puertos de red, bases de datos locales, esquemas de tablas y la descripcion de cada microservicio en el sistema:

### msclientes
* Puerto API: 8081
* Puerto DB Local: 3307
* Base de Datos MySQL: db_clientes
* Descripcion: Registro, perfiles y datos de contacto de clientes.
* Esquema de Tabla (clientes):
  * id_cliente (BIGINT, Primary Key, Auto Increment)
  * nombre (VARCHAR(100), Not Null)
  * apellido (VARCHAR(100), Not Null)
  * email (VARCHAR(150), Not Null, Unique)
  * telefono (VARCHAR(20), Not Null)
  * activo (BOOLEAN, Not Null, Default True)

### msreservas
* Puerto API: 8082
* Puerto DB Local: 3308
* Base de Datos MySQL: db_reservas
* Descripcion: Creacion y administracion de reservas con validaciones de fechas y estados.
* Esquema de Tabla (reservas):
  * id_reserva (BIGINT, Primary Key, Auto Increment)
  * id_cliente (BIGINT, Not Null)
  * id_mesa (BIGINT, Not Null)
  * fecha_reserva (DATE, Not Null)
  * hora_inicio (TIME, Not Null)
  * hora_fin (TIME, Not Null)
  * cantidad_personas (INT, Not Null)
  * estado (VARCHAR(30), Not Null, Default 'PENDIENTE')
  * observaciones (VARCHAR(500))

### msmesas
* Puerto API: 8083
* Puerto DB Local: 3309
* Base de Datos MySQL: db_mesas
* Descripcion: Control de mesas fisicas, ubicacion, capacidad y estados de disponibilidad.
* Esquema de Tabla (mesas):
  * id_mesa (BIGINT, Primary Key, Auto Increment)
  * numero (INT, Not Null, Unique)
  * capacidad (INT, Not Null)
  * ubicacion (VARCHAR(100), Not Null)
  * disponible (BOOLEAN, Not Null, Default True)

### msmenu
* Puerto API: 8084
* Puerto DB Local: 3310
* Base de Datos MySQL: db_menu
* Descripcion: Carta o menu digital del restaurante (platos, categorias y precios).
* Esquema de Tabla (platos):
  * id_plato (BIGINT, Primary Key, Auto Increment)
  * nombre (VARCHAR(150), Not Null)
  * descripcion (VARCHAR(500))
  * precio (DECIMAL(10,2), Not Null)
  * categoria (VARCHAR(100), Not Null)
  * disponible (BOOLEAN, Not Null, Default True)

### mspedidos
* Puerto API: 8085
* Puerto DB Local: 3311
* Base de Datos MySQL: db_pedidos
* Descripcion: Comandas tomadas en las mesas enlazadas a reservas y platos del menu.
* Esquema de Tabla (pedidos):
  * id_pedido (BIGINT, Primary Key, Auto Increment)
  * id_reserva (BIGINT, Not Null)
  * id_plato (BIGINT, Not Null)
  * cantidad (INT, Not Null)
  * precio_unitario (DECIMAL(10,2), Not Null)
  * estado (VARCHAR(30), Not Null, Default 'PENDIENTE')

### msempleados
* Puerto API: 8086
* Puerto DB Local: 3312
* Base de Datos MySQL: db_empleados
* Descripcion: Control del personal del restaurante, roles, cargos y datos de contacto.
* Esquema de Tabla (empleados):
  * id_empleado (BIGINT, Primary Key, Auto Increment)
  * nombre (VARCHAR(100), Not Null)
  * apellido (VARCHAR(100), Not Null)
  * cargo (VARCHAR(100), Not Null)
  * email (VARCHAR(150), Not Null, Unique)
  * telefono (VARCHAR(20), Not Null)
  * activo (BOOLEAN, Not Null, Default True)

### mspagos
* Puerto API: 8087
* Puerto DB Local: 3313
* Base de Datos MySQL: db_pagos
* Descripcion: Procesamiento de pagos, control de transacciones y estados de facturacion.
* Esquema de Tabla (pagos):
  * id_pago (BIGINT, Primary Key, Auto Increment)
  * id_reserva (BIGINT, Not Null)
  * monto (DECIMAL(10,2), Not Null)
  * metodo_pago (VARCHAR(50), Not Null)
  * estado (VARCHAR(30), Not Null, Default 'PENDIENTE')
  * fecha_pago (DATETIME, Not Null, Default Current_Timestamp)

### msnotificaciones
* Puerto API: 8088
* Puerto DB Local: 3314
* Base de Datos MySQL: db_notificaciones
* Descripcion: Disparadores y envios de notificaciones por email o SMS a clientes.
* Esquema de Tabla (notificaciones):
  * id_notificacion (BIGINT, Primary Key, Auto Increment)
  * id_cliente (BIGINT, Not Null)
  * tipo (VARCHAR(50), Not Null)
  * mensaje (VARCHAR(1000), Not Null)
  * fecha_envio (DATETIME, Not Null, Default Current_Timestamp)
  * leida (BOOLEAN, Not Null, Default False)

### msreportes
* Puerto API: 8089
* Puerto DB Local: 3315
* Base de Datos MySQL: db_reportes
* Descripcion: Estadisticas generales y reportes financieros o de consumo.
* Esquema de Tabla (reportes):
  * id_reporte (BIGINT, Primary Key, Auto Increment)
  * tipo (VARCHAR(100), Not Null)
  * fecha_generacion (DATETIME, Not Null, Default Current_Timestamp)
  * descripcion (VARCHAR(500))
  * datos (TEXT)

### msinventario
* Puerto API: 8090
* Puerto DB Local: 3316
* Base de Datos MySQL: db_inventario
* Descripcion: Control de stock de insumos fisicos con alertas de stock minimo.
* Esquema de Tabla (inventario):
  * id_item (BIGINT, Primary Key, Auto Increment)
  * nombre (VARCHAR(150), Not Null)
  * descripcion (VARCHAR(500))
  * cantidad (INT, Not Null, Default 0)
  * unidad (VARCHAR(50), Not Null)
  * stock_minimo (INT, Not Null, Default 0)

### api-gateway
* Puerto API: 8080
* Puerto DB Local: No aplica
* Base de Datos MySQL: No aplica
* Descripcion: Punto de entrada unificado que enruta de manera inteligente las solicitudes a cada uno de los microservicios correspondientes segun el path de la URL.

---

## Como Iniciar el Proyecto Localmente

### Requisitos Previos

* Docker Desktop instalado y en ejecucion.
* Maven y Java 17 o superior (necesarios unicamente si deseas compilar de manera manual sin Docker).

### Paso 1: Compilar y Construir las Imagenes Docker

Desde la raiz del proyecto, ejecuta el siguiente comando para compilar el codigo fuente de todos los modulos utilizando Maven e inicializar las imagenes Docker:

```bash
docker-compose build --no-cache
```

### Paso 2: Levantar todos los Servicios y Bases de Datos

Para encender el cluster completo de contenedores en segundo plano:

```bash
docker-compose up -d
```

Este comando iniciara las 10 instancias de bases de datos de forma aislada, ejecutara los scripts de inicializacion y las migraciones de Flyway, y posteriormente arrancara los microservicios en el orden configurado en depends_on.

### Paso 3: Monitorear Logs de un Servicio Especifico

Si deseas inspeccionar el comportamiento o logs en tiempo real de algun microservicio (por ejemplo, el de reservas):

```bash
docker-compose logs -f ms-reservas
```

### Paso 4: Detener y Limpiar el Entorno

Para apagar los contenedores y remover las redes internas creadas por Docker Compose:

```bash
docker-compose down
```

### Resolucion de Problemas Comunes

#### 1. Error "failed to connect to the docker API ... no such file or directory"
Este error ocurre si el servicio o daemon de Docker no esta corriendo en tu sistema.
* **Solucion**: Inicia el daemon de Docker:
  ```bash
  sudo systemctl start docker
  ```

#### 2. Error "permission denied while trying to connect to the docker API"
Ocurre si tu usuario actual no tiene permisos suficientes para acceder al socket de Docker (`/var/run/docker.sock`).
* **Solucion rapida**: Ejecuta los comandos anteponiendo `sudo` (por ejemplo: `sudo docker-compose up -d`).
* **Solucion permanente**: Agrega tu usuario al grupo de Docker para ejecutar comandos sin `sudo`:
  ```bash
  sudo usermod -aG docker $USER
  ```
  *(Despues de ejecutar esto, cierra y abre una nueva terminal o ejecuta `newgrp docker` para aplicar los cambios).*

#### 3. Advertencia "Docker Compose requires buildx plugin to be installed"
Ocurre cuando no tienes instalado el plugin Buildx, necesario para las compilaciones multi-etapa de Docker.
* **Solucion en Arch Linux**:
  ```bash
  sudo pacman -S docker-buildx
  ```
* **Solucion en Debian/Ubuntu**:
  ```bash
  sudo apt-get install docker-buildx-plugin
  ```

---

## Conexion a Bases de Datos Locales

Para inspeccionar y realizar consultas directas a los datos del sistema en ejecucion:

1. Abre tu herramienta de administracion de bases de datos favorita (HeidiSQL, DBeaver, MySQL Workbench, etc.).
2. Crea una nueva conexion con los siguientes datos comunes:
   * Host: 127.0.0.1 (o localhost)
   * Usuario: root
   * Contrasena: root
3. Asigna el Puerto Local correspondiente de la tabla de microservicios segun la base de datos que desees conectar (por ejemplo, puerto 3308 para inspeccionar db_reservas).

---

## Documentacion de APIs y Swagger UI

Dado que el proyecto tiene integrada la dependencia springdoc-openapi, es posible acceder a la interfaz interactiva de Swagger UI para cada microservicio de forma directa. Esto te permitira ver los endpoints detallados, esquemas de entrada/salida y realizar pruebas directamente.

Para acceder a la documentacion interactiva de cada microservicio en ejecucion local, ingresa a las siguientes direcciones en tu navegador:

* msclientes Swagger UI: http://localhost:8081/swagger-ui.html
* msreservas Swagger UI: http://localhost:8082/swagger-ui.html
* msmesas Swagger UI: http://localhost:8083/swagger-ui.html
* msmenu Swagger UI: http://localhost:8084/swagger-ui.html
* mspedidos Swagger UI: http://localhost:8085/swagger-ui.html
* msempleados Swagger UI: http://localhost:8086/swagger-ui.html
* mspagos Swagger UI: http://localhost:8087/swagger-ui.html
* msnotificaciones Swagger UI: http://localhost:8088/swagger-ui.html
* msreportes Swagger UI: http://localhost:8089/swagger-ui.html
* msinventario Swagger UI: http://localhost:8090/swagger-ui.html

---

## Plantillas JSON para Pruebas (Postman)

Puedes realizar peticiones directamente al API Gateway (puerto 8080) utilizando la coleccion de Postman incluida en el repositorio:
[postman/SistemaReservas.postman_collection.json](file:///c:/Users/joaxo/Downloads/Fullstack_2/SistemaReservas_Final/SistemaReservas/postman/SistemaReservas.postman_collection.json)

A continuacion, se muestran plantillas JSON de ejemplo para las solicitudes de creacion y modificacion de recursos:

### Crear Cliente
* Endpoint: POST http://localhost:8080/api/v1/clientes
* Body JSON:
```json
{
  "nombre": "Joaquin",
  "apellido": "Oyarzun",
  "email": "joaquin.oyarzun@example.com",
  "telefono": "+56912345678"
}
```

### Crear Reserva
* Endpoint: POST http://localhost:8080/api/v1/reservas
* Body JSON:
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

### Crear Insumo en Inventario
* Endpoint: POST http://localhost:8080/api/v1/inventario
* Body JSON:
```json
{
  "nombre": "Papas Fritas",
  "descripcion": "Papas prefritas congeladas en baston",
  "cantidad": 100,
  "unidad": "kg",
  "stockMinimo": 20
}
```

### Modificar Item de Inventario Completo
* Endpoint: PUT http://localhost:8080/api/v1/inventario/1
* Body JSON:
```json
{
  "nombre": "Papas Fritas Premium",
  "descripcion": "Papas artesanales cortadas a mano",
  "cantidad": 80,
  "unidad": "kg",
  "stockMinimo": 25
}
```

### Ajustar Stock de Inventario Parcial
* Endpoint: PATCH http://localhost:8080/api/v1/inventario/1/cantidad?cantidad=-10
* Descripcion: Este endpoint no requiere body en formato JSON, la cantidad a sumar o restar del inventario se envia directamente en la URL como Query Parameter.


---

## Pruebas Unitarias y Cobertura de Código (JaCoCo)

El proyecto cuenta con un entorno completo de pruebas automatizadas para garantizar la confiabilidad y calidad del código en las capas de **Controlador (REST API)** y **Servicio (Lógica de Negocio)**.

### Pilas Tecnológicas Utilizadas para Pruebas:
* **JUnit 5**: Framework para la ejecución de pruebas.
* **Mockito**: Creación de simulacros (mocks) de dependencias (repositorios y servicios).
* **MockMvc**: Simulación de peticiones HTTP (GET, POST, PUT, PATCH, DELETE) sobre los controladores de Spring Boot.
* **JaCoCo (Java Code Coverage)**: Análisis del porcentaje de líneas y ramas de código cubiertas por los tests.

### Comandos de Ejecución de Pruebas:

Desde la raíz del proyecto (donde se encuentra el `pom.xml` padre), puedes ejecutar:

* **Correr pruebas de todo el proyecto y generar reportes**:
  ```bash
  mvn clean test
  ```
* **Correr pruebas únicamente de un microservicio específico** (ej. `msclientes`):
  ```bash
  mvn clean test -pl msclientes
  ```

### Visualización de Reportes de Cobertura (JaCoCo):
Cada vez que se ejecutan los tests de forma exitosa, se compila un reporte HTML independiente en la ruta de cada microservicio:
`[nombre-del-microservicio]/target/site/jacoco/index.html`

Enlaces locales a los reportes individuales:
* **msclientes**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/msclientes/target/site/jacoco/index.html)
* **msreservas**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/msreservas/target/site/jacoco/index.html)
* **msmesas**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/msmesas/target/site/jacoco/index.html)
* **msmenu**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/msmenu/target/site/jacoco/index.html)
* **mspedidos**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/mspedidos/target/site/jacoco/index.html)
* **msempleados**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/msempleados/target/site/jacoco/index.html)
* **mspagos**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/mspagos/target/site/jacoco/index.html)
* **msnotificaciones**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/msnotificaciones/target/site/jacoco/index.html)
* **msinventario**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/msinventario/target/site/jacoco/index.html)
* **msreportes**: [Ver Cobertura](file:///home/juegolote/Fullstack/Fullstack/msreportes/target/site/jacoco/index.html)

---

## Estrategia de Branching (GitHub Flow)

Para coordinar el desarrollo de caracteristicas de manera estructurada en el equipo, se utiliza la metodologia GitHub Flow:

1. Crear una rama a partir de main: Cada nueva tarea, feature o correccion debe desarrollarse en su propia rama con un nombre descriptivo.
   ```bash
   git checkout -b feature/agregar-api-gateway
   ```
2. Realizar Commits descriptivos: Registrar los cambios de forma clara bajo el estandar Conventional Commits.
   ```bash
   git commit -m "feat: implementar api-gateway con Spring Cloud Gateway"
   ```
3. Subir la rama al repositorio remoto:
   ```bash
   git push origin feature/agregar-api-gateway
   ```
4. Abrir un Pull Request (PR): Crear el PR en GitHub contra la rama main para revision de codigo por parte del equipo.
5. Ejecucion de Pruebas e Integracion: Validar que los pipelines de integracion continua pasen con exito y la cobertura de codigo con JaCoCo sea la esperada.
6. Fusion a main: Una vez aprobado el PR por el equipo, realizar la integracion y eliminar la rama del repositorio remoto.

---

## Guia de Despliegue en la Nube (Cloud Deployment)

El diseno del sistema basado en microservicios dockerizados y parametrizados a traves de variables de entorno permite un despliegue directo en multiples plataformas cloud. A continuacion, se presenta una guia detallada con las arquitecturas de despliegue sugeridas y los cambios tecnicos requeridos para entornos de produccion.

### Modelos de Arquitectura Recomendados

#### Servidor Virtual Unico (VPS / VM)
Consiste en aprovisionar una maquina virtual (por ejemplo, AWS EC2, DigitalOcean Droplet o Google Compute Engine) donde se configure Docker y Docker Compose para correr todo el stack de la misma manera que en local.
* Adecuado para: Entornos de prueba, demos o staging.
* Recursos minimos: Se requiere un servidor con al menos 8 GB o 16 GB de memoria RAM para soportar los 11 contenedores Java/Spring Boot y las instancias de MySQL de forma estable.

#### Servicios de Contenedores Gestionados (Recomendado)
Consiste en subir las imagenes de los contenedores a un registro de imagenes (como AWS ECR, Docker Hub o Google Container Registry) y desplegar cada microservicio de manera independiente en servicios cloud optimizados para contenedores como AWS ECS (con Fargate), Google Cloud Run o Azure Container Apps.
* Adecuado para: Entornos de produccion reales, escalables y con alta disponibilidad.
* Ventajas: Escalabilidad automatica independiente para cada microservicio, administracion de carga nativa y ausencia de servidores fisicos que mantener.

### Cambios Tecnicos Necesarios para Produccion en la Nube

Para garantizar la seguridad, persistencia y rendimiento del sistema en la nube, es necesario realizar las siguientes adecuaciones:

#### 1. Migracion a un Servicio de Base de Datos Relacional Gestionado
En produccion, no se recomienda ejecutar bases de datos MySQL dentro de contenedores efimeros (como los definidos en el docker-compose.yml local) debido al riesgo de perdida de datos ante reinicios.
* Accion: Crear una instancia de base de datos gestionada en la nube utilizando servicios como AWS RDS o Google Cloud SQL. Para optimizar costos, se puede configurar una sola base de datos MySQL en la nube y crear en ella los 10 esquemas independientes (db_clientes, db_reservas, etc.).
* Configuracion: Reemplazar las variables de entorno SPRING_DATASOURCE_URL en los contenedores de los microservicios para que apunten al endpoint de conexion del servicio cloud de base de datos, en lugar del host del contenedor local.

#### 2. Gestion Segura de Credenciales y Secretos
Los archivos de propiedades locales utilizan actualmente contrasenas predeterminadas en texto plano (root/root). Esto representa un alto riesgo de seguridad en produccion.
* Accion: Utilizar servicios de gestion de secretos cloud como AWS Secrets Manager, AWS Systems Manager Parameter Store o Azure Key Vault para inyectar de forma segura las credenciales de base de datos en tiempo de ejecucion.
* Configuracion: Modificar los entornos de ejecucion para mapear las variables SPRING_DATASOURCE_USERNAME y SPRING_DATASOURCE_PASSWORD desde el almacen de secretos del proveedor cloud.

#### 3. Resolucion de Nombres y Service Discovery
En el entorno local, el API Gateway enruta las peticiones basandose en la red bridge interna de Docker (por ejemplo, mapeando MS_CLIENTES_URI=http://ms-clientes:8081).
* Accion: Si los contenedores son desplegados en servicios independientes como Google Cloud Run o AWS ECS sin una red local compartida, se debe configurar un servicio de Service Discovery (como AWS Cloud Map o Eureka Server) o bien actualizar las variables de entorno de enrutamiento del API Gateway con las URLs internas o publicas reales provistas por la plataforma en la nube para cada servicio.

#### 4. Seguridad de Red y Configuracion de CORS / SSL
* Accion: Habilitar certificados SSL/TLS (HTTPS) para el API Gateway mediante un balanceador de carga o un servicio proxy en la nube (como Cloudflare o AWS Application Load Balancer).
* Configuracion: Configurar adecuadamente el control de CORS en el API Gateway y los microservicios para autorizar unicamente las peticiones HTTP originadas desde el dominio oficial de la aplicacion cliente/frontend, y bloquear accesos no autorizados en los puertos individuales de los microservicios (restringiendolos para que solo acepten trafico interno proveniente del API Gateway).

#### 5. Optimizacion de Recursos con Compilacion Nativa (Spring Native)
Las aplicaciones Spring Boot estandar basadas en JVM pueden tener tiempos de arranque mas lentos y requerir mas memoria RAM.
* Accion: Compilar los microservicios utilizando el perfil nativo de GraalVM preconfigurado en el pom.xml. Ejecutando la construccion con el comando `mvn clean package -Pnative`, el compilador genera un binario nativo que reduce el uso de memoria a unos 30-50 MB por microservicio y disminuye el tiempo de inicio a milisegundos, optimizando en gran medida los costos de alojamiento en la nube.