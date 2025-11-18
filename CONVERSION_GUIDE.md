# API de Gestión de Museos - Guía de Conversión C# a Java

## Resumen de la Conversión

Este documento describe la conversión del proyecto de C# ASP.NET Core a Java Spring Boot.

## Archivos Creados

### Estructura del Proyecto Java

```
MuseumSearchDBAPI/
├── src/main/
│   ├── java/com/museum/gestionmuseosapi/
│   │   ├── GestionMuseosApiApplication.java      # Clase principal (equivalente a Program.cs)
│   │   ├── config/
│   │   │   └── DatabaseConfig.java                # Configuración DB (equivalente a Connection.cs)
│   │   ├── controllers/
│   │   │   ├── MuseumController.java              # Búsqueda de museos
│   │   │   ├── UserLoginController.java           # Login de usuarios
│   │   │   ├── EraseMuseumController.java         # Eliminar museos
│   │   │   └── GetUsersController.java            # Obtener usuarios
│   │   └── models/
│   │       ├── Museo.java                         # Modelo de museo
│   │       ├── Usuario.java                       # Modelo de usuario
│   │       ├── LoginRequest.java                  # Request de login
│   │       ├── EraseMuseumRequest.java            # Request para eliminar
│   │       └── GetUsersRequest.java               # Request para obtener usuarios
│   └── resources/
│       ├── application.properties                 # Configuración principal
│       └── application-development.properties     # Configuración de desarrollo
├── pom.xml                                        # Maven configuration (equivalente a .csproj)
├── .gitignore                                     # Archivos a ignorar en Git
├── Dockerfile_Java                                # Dockerfile para Java
├── run-java.ps1                                   # Script para ejecutar en Windows
└── README_JAVA.md                                 # Documentación completa
```

## Tabla de Equivalencias

| Concepto          | C# (.NET)                    | Java (Spring Boot)              |
|-------------------|------------------------------|---------------------------------|
| Framework         | ASP.NET Core                 | Spring Boot                     |
| Servidor Web      | Kestrel                      | Tomcat (embebido)              |
| Puerto por defecto| 5000/5001                    | 8080                           |
| ORM/DB Access     | Npgsql                       | Spring JDBC Template           |
| DI Container      | Built-in .NET DI             | Spring IoC Container           |
| Configuración     | appsettings.json             | application.properties         |
| API Docs          | NSwag/Swagger                | Springdoc OpenAPI              |
| Anotaciones REST  | `[ApiController]`            | `@RestController`              |
|                   | `[Route]`                    | `@RequestMapping`              |
|                   | `[HttpGet]`                  | `@GetMapping`                  |
|                   | `[HttpPost]`                 | `@PostMapping`                 |
|                   | `[FromBody]`                 | `@RequestBody`                 |
| Tipos de retorno  | `IActionResult`              | `ResponseEntity<T>`            |
| Null Safety       | Nullable reference types     | Optional<T> / @Nullable        |
| Build Tool        | dotnet CLI / MSBuild         | Maven / Gradle                 |
| Package Manager   | NuGet                        | Maven Central                  |

## Dependencias Maven Equivalentes

### ASP.NET Core → Spring Boot

| NuGet Package                          | Maven Dependency                                |
|----------------------------------------|------------------------------------------------|
| Microsoft.AspNetCore.OpenApi           | springdoc-openapi-starter-webmvc-ui           |
| Npgsql                                 | postgresql (org.postgresql)                    |
| Microsoft.EntityFrameworkCore.InMemory | spring-boot-starter-jdbc                       |
| NSwag.AspNetCore                       | springdoc-openapi-starter-webmvc-ui           |

## Cambios de Código Principales

### 1. Program.cs → GestionMuseosApiApplication.java

**C# (Program.cs):**
```csharp
var builder = WebApplication.CreateBuilder(args);
builder.Services.AddOpenApi();
builder.Services.AddControllers();

var app = builder.Build();
app.MapControllers();
app.Run();
```

**Java (GestionMuseosApiApplication.java):**
```java
@SpringBootApplication
public class GestionMuseosApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(GestionMuseosApiApplication.class, args);
    }
}
```

### 2. Connection.cs → DatabaseConfig.java

**C# (Connection.cs):**
```csharp
public class Connection {
    public NpgsqlConnection DBConnection = null;
    
    private NpgsqlConnection CreateConnection() {
        var connection_string = new NpgsqlConnectionStringBuilder();
        connection_string.Host = Environment.GetEnvironmentVariable("DB_HOST");
        // ...
        DBConnection = new NpgsqlConnection(connection_string.ConnectionString);
        DBConnection.Open();
        return DBConnection;
    }
}
```

**Java (DatabaseConfig.java):**
```java
@Configuration
public class DatabaseConfig {
    @Value("${spring.datasource.url}")
    private String dbUrl;
    
    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUrl(dbUrl);
        // ...
        return dataSource;
    }
    
    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
```

### 3. Controladores

**C# (MuseumController.cs):**
```csharp
[ApiController]
[Route("api/[controller]")]
public class MuseumController : ControllerBase {
    [HttpGet("{query?}")]
    public IActionResult SearchMuseum(string query) {
        var con = new Connection();
        con.connectToDB();
        
        var command = new NpgsqlCommand(sql_query, con.DBConnection);
        var reader = command.ExecuteReader();
        // ...
        return Ok(query_results);
    }
}
```

**Java (MuseumController.java):**
```java
@RestController
@RequestMapping("/api/museum")
public class MuseumController {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @GetMapping({"", "/{query}"})
    public ResponseEntity<List<Museo>> searchMuseum(
        @PathVariable(required = false) String query) {
        
        List<Museo> results = jdbcTemplate.query(sqlQuery, 
            new Object[]{searchPattern}, 
            (rs, rowNum) -> new Museo(/*...*/));
        
        return ResponseEntity.ok(results);
    }
}
```

### 4. Modelos

**C# (Museo.cs):**
```csharp
public class Museo {
    public int museo_id { get; set; }
    public string nombre { get; set; }
    // ...
    
    public Museo(int _museo_id, string _nombre, /*...*/) {
        museo_id = _museo_id;
        nombre = _nombre;
    }
}
```

**Java (Museo.java):**
```java
public class Museo {
    @JsonProperty("museo_id")
    private int museoId;
    
    @JsonProperty("nombre")
    private String nombre;
    // ...
    
    public Museo() {} // Constructor sin parámetros requerido
    
    public Museo(int museoId, String nombre, /*...*/) {
        this.museoId = museoId;
        this.nombre = nombre;
    }
    
    // Getters y Setters
    public int getMuseoId() { return museoId; }
    public void setMuseoId(int museoId) { this.museoId = museoId; }
    // ...
}
```

## Configuración de Variables de Entorno

### C# (appsettings.json + Environment Variables)
```json
{
  "ConnectionStrings": {
    "DefaultConnection": "Host=${DB_HOST};Port=${DB_PORT};..."
  }
}
```

### Java (application.properties)
```properties
spring.datasource.url=jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_DATABASE}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

## Cómo Ejecutar

### Requisitos:
1. Java 17 o superior
2. Maven 3.6+
3. PostgreSQL

### Pasos:

1. **Configurar variables de entorno** (PowerShell):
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

2. **Opción A - Usar script:**
```powershell
.\run-java.ps1
```

3. **Opción B - Maven directo:**
```bash
mvn spring-boot:run
```

4. **Acceder a la aplicación:**
- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html

## URLs de los Endpoints

Los endpoints mantienen las mismas rutas que en C#:

| Endpoint                      | Método | Descripción              |
|-------------------------------|--------|--------------------------|
| `/api/museum/{query}`         | GET    | Buscar museos            |
| `/api/userlogin/login`        | POST   | Login de usuario         |
| `/api/erasemuseum/erase`      | POST   | Eliminar museo           |
| `/api/getusers/getusers`      | POST   | Obtener lista usuarios   |

## Notas Importantes

1. **Puerto**: Spring Boot usa el puerto 8080 por defecto (vs 5000/5001 en .NET)
2. **Swagger UI**: La ruta es `/swagger-ui.html` (vs `/swagger` en .NET)
3. **JdbcTemplate**: Reemplaza a NpgsqlCommand/NpgsqlDataReader
4. **Dependency Injection**: `@Autowired` reemplaza a la inyección de constructor de .NET
5. **JSON Serialization**: Jackson reemplaza a System.Text.Json
6. **Getters/Setters**: Java requiere getters/setters explícitos (o usar Lombok)

## Ventajas de la Versión Java

1. ✅ Ecosistema maduro y amplio de Spring
2. ✅ Excelente soporte de IDEs (IntelliJ IDEA, Eclipse)
3. ✅ Gran comunidad y documentación
4. ✅ Portabilidad multiplataforma con JVM
5. ✅ Spring Boot Actuator para monitoreo
6. ✅ Integración nativa con herramientas empresariales

## Próximos Pasos Recomendados

1. 🔧 Agregar Spring Boot Actuator para health checks
2. 🔐 Implementar Spring Security para autenticación
3. 📝 Agregar logging con SLF4J/Logback
4. ✅ Crear tests unitarios con JUnit 5
5. 🐳 Configurar docker-compose para PostgreSQL
6. 📊 Agregar métricas con Micrometer
7. 🔄 Implementar cacheo con Spring Cache
8. 📦 Configurar CI/CD pipeline

## Soporte

Para preguntas o problemas, consulta:
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring JDBC Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/data-access.html#jdbc)
- [Springdoc OpenAPI](https://springdoc.org/)
