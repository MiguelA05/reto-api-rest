# API de usuarios · Spring Boot

API REST de registro, consulta y gestión de usuarios. El [controlador](src/main/java/co/edu/uniquindio/reto_api_rest/controller/UsuarioController.java) también expone operaciones de login y recuperación de clave.

## Inicio local

Usa JDK 21. Ejecuta `./mvnw spring-boot:run` desde la raíz o `.\mvnw.cmd spring-boot:run` en Windows. Abre `http://localhost:8080/swagger-ui.html`. El controlador guarda los usuarios en un mapa en memoria: al reiniciar el proceso se pierden los usuarios registrados durante la sesión. PostgreSQL no es necesario para este recorrido.

El servicio `app` de [docker-compose.yml](docker-compose.yml) declara un contexto de compilación sin un Dockerfile en la raíz de esta revisión. El arranque con Maven evita esa dependencia.

## Registrar, autenticar y consultar un usuario

En una segunda terminal PowerShell, con la API en ejecución:

```powershell
$base = 'http://localhost:8080/api/usuarios'
$email = "demo-$([guid]::NewGuid())@example.org"
$registro = @{ nombre = 'Usuario de prueba'; email = $email; password = 'demo-local' }
$usuario = Invoke-RestMethod -Method Post -Uri "$base/registro" -ContentType 'application/json' -Body ($registro | ConvertTo-Json)
$usuario.id

$acceso = @{ email = $email; password = 'demo-local' }
Invoke-RestMethod -Method Post -Uri "$base/login" -ContentType 'application/json' -Body ($acceso | ConvertTo-Json)
Invoke-RestMethod -Uri "$base/$($usuario.id)"
```

El registro responde **201** e incluye el identificador generado. Repetir el registro con el mismo correo devuelve **400**. El login correcto responde **200** con un token simulado; una contraseña incorrecta devuelve **401**. Usa datos ficticios para probar este ejercicio de autenticación en memoria.

## Referencia de la API

Consulta la [guía de endpoints](src/main/java/co/edu/uniquindio/reto_api_rest/controller/README_ENDPOINTS.md) para los cuerpos de las solicitudes. Registra un usuario de prueba mediante `POST /api/usuarios/registro`, inicia sesión con `POST /api/usuarios/login` y consulta el registro por su identificador. La [guía de Swagger](README_SWAGGER.md) describe la documentación interactiva.
