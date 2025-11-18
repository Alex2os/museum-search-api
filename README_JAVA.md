# Gestión Museos API - Java Spring Boot

API REST para la gestión y búsqueda de museos, convertida de C# ASP.NET Core a Java Spring Boot.

## Descripción

Este proyecto es una API REST que permite:
- Buscar museos por nombre (case-insensitive)
- Login de usuarios
- Eliminar museos (con validación de permisos)
- Obtener lista de usuarios (con validación de permisos)

## Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Web** - Para controladores REST
- **Spring JDBC** - Para conexión a base de datos
- **PostgreSQL** - Base de datos
- **Springdoc OpenAPI** - Documentación API (Swagger)
- **Maven** - Gestión de dependencias

## Estructura del Proyecto

```
src/main/java/com/museum/gestionmuseosapi/
├── GestionMuseosApiApplication.java    # Clase principal
├── config/
│   └── DatabaseConfig.java             # Configuración de BD
├── controllers/
│   ├── MuseumController.java           # Búsqueda de museos
│   ├── UserLoginController.java        # Login de usuarios
│   ├── EraseMuseumController.java      # Eliminar museos
│   └── GetUsersController.java         # Obtener usuarios
└── models/
    ├── Museo.java                      # Modelo de museo
    ├── Usuario.java                    # Modelo de usuario
    ├── LoginRequest.java               # Request de login
    ├── EraseMuseumRequest.java         # Request para eliminar
    └── GetUsersRequest.java            # Request para obtener usuarios

src/main/resources/
├── application.properties              # Configuración principal
└── application-development.properties  # Configuración de desarrollo
```

## Configuración

### Variables de Entorno Requeridas

Configura las siguientes variables de entorno antes de ejecutar la aplicación:

```bash
# Base de datos PostgreSQL
DB_HOST=localhost
DB_PORT=5432
DB_DATABASE=museos_db
DB_USERNAME=tu_usuario
DB_PASSWORD=tu_password

# Seguridad
AUTHORIZED_ROLE=admin
ERASE_MUSEUM=erase_action
GET_USERS=get_users_action
```

### Archivo application.properties

El archivo `src/main/resources/application.properties` usa estas variables:

```properties
spring.datasource.url=jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_DATABASE}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

## Instalación y Ejecución

### Prerequisitos

- Java 17 o superior
- Maven 3.6+
- PostgreSQL instalado y en ejecución
- Base de datos configurada con las tablas necesarias

### Pasos para ejecutar

1. **Clonar el repositorio**
   ```bash
   git clone <repository-url>
   cd MuseumSearchDBAPI
   ```

2. **Configurar variables de entorno**
   
   En Windows PowerShell:
   ```powershell
   $env:DB_HOST="localhost"
   $env:DB_PORT="5432"
   $env:DB_DATABASE="museos_db"
   $env:DB_USERNAME="postgres"
   $env:DB_PASSWORD="tu_password"
   $env:AUTHORIZED_ROLE="admin"
   $env:ERASE_MUSEUM="erase"
   $env:GET_USERS="getusers"
   ```

3. **Compilar el proyecto**
   ```bash
   mvn clean install
   ```

4. **Ejecutar la aplicación**
   ```bash
   mvn spring-boot:run
   ```

   O ejecutar el JAR generado:
   ```bash
   java -jar target/gestion-museos-api-1.0.0.jar
   ```

5. **Acceder a la API**
   - API: `http://localhost:8080`
   - Swagger UI: `http://localhost:8080/swagger-ui.html`
   - OpenAPI Docs: `http://localhost:8080/openapi/v1.json`

## Endpoints de la API

### 1. Buscar Museos
```
GET /api/museum/{query}
GET /api/museum
```
**Parámetros:**
- `query` (opcional): Texto a buscar en el nombre del museo

**Respuesta:** Lista de museos que coinciden con la búsqueda

**Ejemplo:**
```bash
curl http://localhost:8080/api/museum/arte
```

### 2. Login de Usuario
```
POST /api/userlogin/login
```
**Body (JSON):**
```json
{
  "username": "nombre_usuario",
  "password": "contraseña"
}
```

**Respuesta exitosa:**
```json
{
  "success": true,
  "role": "user"
}
```

### 3. Eliminar Museo
```
POST /api/erasemuseum/erase
```
**Body (JSON):**
```json
{
  "role": "admin",
  "action": "erase",
  "museo_id": 1
}
```

**Respuesta exitosa:**
```json
{
  "success": true,
  "message": "The query has been executed correctly. Erased (1) museum.",
  "rows_affected": 1
}
```

### 4. Obtener Usuarios
```
POST /api/getusers/getusers
```
**Body (JSON):**
```json
{
  "role": "admin",
  "action": "getusers"
}
```

**Respuesta:** Lista de usuarios (sin contraseñas)

## Diferencias con la Versión C#

### Cambios Principales:

1. **Framework**: ASP.NET Core → Spring Boot
2. **Lenguaje**: C# → Java
3. **ORM/Database**: Npgsql → Spring JDBC Template
4. **Dependency Injection**: Built-in .NET DI → Spring @Autowired
5. **Configuración**: appsettings.json → application.properties
6. **Documentación API**: NSwag → Springdoc OpenAPI

### Equivalencias:

| C# (.NET)               | Java (Spring Boot)           |
|------------------------|------------------------------|
| `[ApiController]`      | `@RestController`            |
| `[Route]`              | `@RequestMapping`            |
| `[HttpGet]`            | `@GetMapping`                |
| `[HttpPost]`           | `@PostMapping`               |
| `[FromBody]`           | `@RequestBody`               |
| `IActionResult`        | `ResponseEntity<T>`          |
| `NpgsqlConnection`     | `JdbcTemplate`               |
| `var`                  | Type inference con `var` (Java 10+) |
| `namespace`            | `package`                    |

## Docker

### Dockerfile

El Dockerfile está incluido en el proyecto. Para construir y ejecutar:

```bash
# Construir imagen
docker build -t gestion-museos-api .

# Ejecutar contenedor
docker run -p 8080:8080 \
  -e DB_HOST=host.docker.internal \
  -e DB_PORT=5432 \
  -e DB_DATABASE=museos_db \
  -e DB_USERNAME=postgres \
  -e DB_PASSWORD=password \
  -e AUTHORIZED_ROLE=admin \
  -e ERASE_MUSEUM=erase \
  -e GET_USERS=getusers \
  gestion-museos-api
```

## Desarrollo

### Estructura de Base de Datos Esperada

La aplicación espera las siguientes tablas en PostgreSQL:

- `museo`: Tabla principal de museos
- `tipo_museo`: Tipos de museos
- `municipio`: Municipios
- `usuario`: Usuarios del sistema

## Contribuir

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## Licencia

Este proyecto está bajo licencia MIT.

## Autor

Convertido de C# ASP.NET Core a Java Spring Boot

## Soporte

Para reportar bugs o solicitar features, por favor abre un issue en el repositorio.
