# Script para ejecutar la aplicación Java con variables de entorno
# Uso: .\run-java.ps1

# Configurar variables de entorno
$env:DB_HOST = "localhost"
$env:DB_PORT = "5432"
$env:DB_DATABASE = "museos_db"
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "tu_password_aqui"  # CAMBIAR ESTO
$env:AUTHORIZED_ROLE = "admin"
$env:ERASE_MUSEUM = "erase"
$env:GET_USERS = "getusers"

Write-Host "==================================" -ForegroundColor Green
Write-Host "Gestion Museos API - Java Version" -ForegroundColor Green
Write-Host "==================================" -ForegroundColor Green
Write-Host ""

# Verificar si Maven está instalado
$mavenVersion = mvn -version 2>$null
if (-not $mavenVersion) {
    Write-Host "ERROR: Maven no está instalado o no está en el PATH" -ForegroundColor Red
    Write-Host "Por favor instala Maven desde: https://maven.apache.org/download.cgi" -ForegroundColor Yellow
    exit 1
}

Write-Host "Maven encontrado:" -ForegroundColor Cyan
Write-Host $mavenVersion -ForegroundColor Gray
Write-Host ""

# Verificar si Java está instalado
$javaVersion = java -version 2>&1
if (-not $javaVersion) {
    Write-Host "ERROR: Java no está instalado o no está en el PATH" -ForegroundColor Red
    Write-Host "Por favor instala Java 17+ desde: https://adoptium.net/" -ForegroundColor Yellow
    exit 1
}

Write-Host "Java encontrado:" -ForegroundColor Cyan
Write-Host $javaVersion -ForegroundColor Gray
Write-Host ""

# Compilar y ejecutar
Write-Host "Compilando proyecto con Maven..." -ForegroundColor Yellow
mvn clean install

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "Compilación exitosa! Iniciando aplicación..." -ForegroundColor Green
    Write-Host ""
    Write-Host "La aplicación estará disponible en:" -ForegroundColor Cyan
    Write-Host "  - API: http://localhost:8080" -ForegroundColor White
    Write-Host "  - Swagger UI: http://localhost:8080/swagger-ui.html" -ForegroundColor White
    Write-Host "  - OpenAPI Docs: http://localhost:8080/openapi/v1.json" -ForegroundColor White
    Write-Host ""
    
    mvn spring-boot:run
} else {
    Write-Host ""
    Write-Host "ERROR: La compilación falló" -ForegroundColor Red
    exit 1
}
