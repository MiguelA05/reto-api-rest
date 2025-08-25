# 📚 Guía Completa de Endpoints REST con Spring Boot y OpenAPI

## 🎯 Objetivo
Este documento explica paso a paso todas las anotaciones y conceptos utilizados para crear endpoints REST en Spring Boot, incluyendo la documentación con OpenAPI/Swagger.

---

## 🔧 Anotaciones de Spring Boot (Funcionalidad)

### 1. `@RestController`
```java
@RestController
```
**¿Qué hace?**
- Indica que esta clase es un controlador REST
- Combina automáticamente `@Controller` + `@ResponseBody`
- Todos los métodos retornan JSON directamente

**¿Por qué usarla?**
- Simplifica la creación de APIs REST
- No necesitas agregar `@ResponseBody` en cada método
- Spring sabe que debe serializar las respuestas a JSON

**Ejemplo:**
```java
@RestController
public class UsuarioController {
    // Todos los métodos retornan JSON automáticamente
}
```

---

### 2. `@RequestMapping`
```java
@RequestMapping("/api/usuarios")
```
**¿Qué hace?**
- Define la ruta base para todos los endpoints de esta clase
- Evita repetir la misma ruta en cada método
- Es la "prefijo" común para todos los endpoints

**¿Por qué usarla?**
- Organiza mejor el código
- Facilita el mantenimiento
- Evita errores de tipeo en las rutas

**Ejemplo:**
```java
@RequestMapping("/api/usuarios")
public class UsuarioController {
    
    @PostMapping("/registro")        // Ruta completa: /api/usuarios/registro
    @GetMapping("/{id}")            // Ruta completa: /api/usuarios/{id}
    @PutMapping("/{id}")            // Ruta completa: /api/usuarios/{id}
}
```

---

### 3. Anotaciones de Métodos HTTP

#### `@PostMapping`
```java
@PostMapping("/registro")
```
**¿Qué hace?**
- Define un endpoint que responde a peticiones HTTP POST
- Se usa para crear nuevos recursos

**¿Cuándo usar?**
- Registro de usuarios
- Login
- Crear nuevos registros
- Subir archivos

**Ejemplo:**
```java
@PostMapping("/registro")
public ResponseEntity<Map<String, Object>> registrarUsuario(
    @RequestBody Map<String, Object> usuario
) {
    // Lógica para crear usuario
}
```

#### `@GetMapping`
```java
@GetMapping("/{id}")
@GetMapping
```
**¿Qué hace?**
- Define endpoints que responden a peticiones HTTP GET
- Se usa para obtener información (leer datos)

**¿Cuándo usar?**
- Obtener usuario por ID
- Listar todos los usuarios
- Consultar información
- Descargar archivos

**Ejemplo:**
```java
@GetMapping("/{id}")
public ResponseEntity<Map<String, Object>> obtenerUsuario(@PathVariable String id) {
    // Lógica para obtener usuario
}

@GetMapping
public ResponseEntity<Map<String, Object>> listarUsuarios() {
    // Lógica para listar usuarios
}
```

#### `@PutMapping`
```java
@PutMapping("/{id}")
```
**¿Qué hace?**
- Define endpoints que responden a peticiones HTTP PUT
- Se usa para actualizar recursos completos

**¿Cuándo usar?**
- Actualizar información de usuario
- Modificar registros existentes
- Reemplazar recursos completos

**Ejemplo:**
```java
@PutMapping("/{id}")
public ResponseEntity<Map<String, Object>> actualizarUsuario(
    @PathVariable String id,
    @RequestBody Map<String, Object> usuarioActualizado
) {
    // Lógica para actualizar usuario
}
```

#### `@DeleteMapping`
```java
@DeleteMapping("/{id}")
```
**¿Qué hace?**
- Define endpoints que responden a peticiones HTTP DELETE
- Se usa para eliminar recursos

**¿Cuándo usar?**
- Eliminar usuarios
- Borrar registros
- Desactivar recursos

**Ejemplo:**
```java
@DeleteMapping("/{id}")
public ResponseEntity<Map<String, Object>> eliminarUsuario(@PathVariable String id) {
    // Lógica para eliminar usuario
}
```

---

### 4. Anotaciones de Parámetros

#### `@PathVariable`
```java
@GetMapping("/{id}")
public ResponseEntity<Map<String, Object>> obtenerUsuario(
    @PathVariable String id
)
```
**¿Qué hace?**
- Extrae valores de la URL
- Los valores van entre llaves `{id}` en la ruta

**¿Cuándo usar?**
- Para IDs de recursos
- Para nombres de archivos
- Para cualquier valor que vaya en la URL

**Ejemplos de uso:**
```java
// URL: /api/usuarios/123
@GetMapping("/{id}")
public void metodo(@PathVariable String id) {
    // id = "123"
}

// URL: /api/usuarios/123/perfil
@GetMapping("/{id}/perfil")
public void metodo(@PathVariable String id) {
    // id = "123"
}

// Múltiples parámetros
@GetMapping("/{categoria}/{id}")
public void metodo(
    @PathVariable String categoria,
    @PathVariable String id
) {
    // categoria = "usuarios", id = "123"
}
```

#### `@RequestBody`
```java
@PostMapping("/registro")
public ResponseEntity<Map<String, Object>> registrarUsuario(
    @RequestBody Map<String, Object> usuario
)
```
**¿Qué hace?**
- Extrae el cuerpo JSON de la petición HTTP
- Convierte automáticamente JSON a objeto Java

**¿Cuándo usar?**
- En peticiones POST para recibir datos
- En peticiones PUT para recibir datos de actualización
- Siempre que necesites recibir datos del cliente

**Ejemplo de JSON enviado:**
```json
{
    "nombre": "Juan Pérez",
    "email": "juan@email.com",
    "password": "123456"
}
```

**Ejemplo de uso:**
```java
@PostMapping("/registro")
public ResponseEntity<Map<String, Object>> registrarUsuario(
    @RequestBody Map<String, Object> usuario
) {
    String nombre = (String) usuario.get("nombre");
    String email = (String) usuario.get("email");
    String password = (String) usuario.get("password");
    
    // Lógica del registro
}
```

---

## 📚 Anotaciones de OpenAPI/Swagger (Documentación)

### 1. `@Tag`
```java
@Tag(name = "Gestión de Usuarios", description = "Operaciones CRUD para la gestión de usuarios del sistema")
```
**¿Qué hace?**
- Agrupa endpoints en Swagger UI
- Organiza mejor la documentación
- Crea secciones lógicas en la interfaz

**¿Por qué usarla?**
- Mejora la legibilidad de la documentación
- Agrupa endpoints relacionados
- Facilita la navegación en Swagger

**Ejemplo:**
```java
@Tag(name = "Gestión de Usuarios", description = "Operaciones CRUD para la gestión de usuarios del sistema")
public class UsuarioController {
    // Todos los endpoints aparecerán en la sección "Gestión de Usuarios"
}
```

---

### 2. `@Operation`
```java
@Operation(
    summary = "Registrar nuevo usuario",
    description = "Crea un nuevo usuario en el sistema con la información proporcionada"
)
```
**¿Qué hace?**
- Documenta qué hace el endpoint
- Proporciona información para desarrolladores

**Parámetros:**
- **`summary`:** Título corto (aparece en la lista de endpoints)
- **`description`:** Explicación detallada del endpoint

**Ejemplo:**
```java
@PostMapping("/registro")
@Operation(
    summary = "Registrar nuevo usuario",
    description = "Crea un nuevo usuario en el sistema con la información proporcionada. " +
                  "El email debe ser único y todos los campos son obligatorios."
)
public ResponseEntity<Map<String, Object>> registrarUsuario() {
    // Lógica del endpoint
}
```

---

### 3. `@Parameter`
```java
@Parameter(
    description = "ID único del usuario",
    required = true,
    example = "123e4567-e89b-12d3-a456-426614174000"
)
```
**¿Qué hace?**
- Documenta parámetros de entrada
- Proporciona información para probar el endpoint

**Parámetros:**
- **`description`:** Explica qué es el parámetro
- **`required`:** Si es obligatorio (`true`) o opcional (`false`)
- **`example`:** Valor de ejemplo para probar

**Ejemplo:**
```java
@GetMapping("/{id}")
public ResponseEntity<Map<String, Object>> obtenerUsuario(
    @Parameter(
        description = "ID único del usuario a consultar",
        required = true,
        example = "123e4567-e89b-12d3-a456-426614174000"
    )
    @PathVariable String id
) {
    // Lógica del endpoint
}
```

---

### 4. `@ApiResponses` y `@ApiResponse`
```java
@ApiResponses(value = {
    @ApiResponse(
        responseCode = "201",
        description = "Usuario creado exitosamente",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = Map.class)
        )
    ),
    @ApiResponse(
        responseCode = "400",
        description = "Datos de entrada inválidos o usuario ya existe"
    ),
    @ApiResponse(
        responseCode = "500",
        description = "Error interno del servidor"
    )
})
```
**¿Qué hace?**
- Documenta todas las posibles respuestas del endpoint
- Explica qué significa cada código HTTP
- Describe el formato de las respuestas

**Códigos HTTP comunes:**
- **`200`** - OK (Operación exitosa)
- **`201`** - Created (Recurso creado)
- **`400`** - Bad Request (Datos inválidos)
- **`401`** - Unauthorized (No autenticado)
- **`404`** - Not Found (Recurso no encontrado)
- **`500`** - Internal Server Error (Error del servidor)

**Ejemplo completo:**
```java
@PostMapping("/registro")
@ApiResponses(value = {
    @ApiResponse(
        responseCode = "201",
        description = "Usuario creado exitosamente",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = Map.class)
        )
    ),
    @ApiResponse(
        responseCode = "400",
        description = "Datos de entrada inválidos o usuario ya existe"
    ),
    @ApiResponse(
        responseCode = "500",
        description = "Error interno del servidor"
    )
})
public ResponseEntity<Map<String, Object>> registrarUsuario() {
    // Lógica del endpoint
}
```

---

### 5. `@Schema`
```java
@Schema(implementation = Map.class)
```
**¿Qué hace?**
- Define la estructura de los datos
- Permite a Swagger mostrar ejemplos y validaciones
- Mejora la documentación de la API

**¿Por qué usarla?**
- Swagger puede generar ejemplos automáticamente
- Mejora la comprensión de la API
- Facilita las pruebas

**Ejemplo:**
```java
@ApiResponse(
    responseCode = "200",
    description = "Usuario encontrado",
    content = @Content(
        mediaType = "application/json",
        schema = @Schema(implementation = Map.class)
    )
)
```

---

## 🔄 Flujo de una Petición HTTP

```
Cliente → URL → @RequestMapping → @GetMapping/@PostMapping → Método Java → @ResponseBody → JSON
```

### Ejemplo paso a paso:

1. **Cliente envía petición:** `POST /api/usuarios/registro`
2. **Spring encuentra la ruta:** `@RequestMapping("/api/usuarios")` + `@PostMapping("/registro")`
3. **Ejecuta el método:** `registrarUsuario()`
4. **Extrae parámetros:** `@RequestBody Map<String, Object> usuario`
5. **Procesa la lógica:** Validaciones, creación del usuario
6. **Retorna respuesta:** `ResponseEntity` con código HTTP y datos
7. **Spring serializa:** Convierte a JSON automáticamente
8. **Cliente recibe:** Respuesta JSON con código 201

---

## 📝 Ejemplo Completo de un Endpoint

```java
@PostMapping("/registro")                    // 1. Define método HTTP y ruta
@Operation(                                  // 2. Documenta qué hace
    summary = "Registrar nuevo usuario",
    description = "Crea un nuevo usuario en el sistema"
)
@ApiResponses(value = {                      // 3. Documenta respuestas
    @ApiResponse(
        responseCode = "201",
        description = "Usuario creado exitosamente",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = Map.class)
        )
    ),
    @ApiResponse(
        responseCode = "400",
        description = "Datos de entrada inválidos"
    )
})
public ResponseEntity<Map<String, Object>> registrarUsuario(
    @Parameter(                               // 4. Documenta parámetros
        description = "Datos del usuario a registrar",
        required = true,
        example = "{\"nombre\":\"Juan\",\"email\":\"juan@email.com\"}"
    )
    @RequestBody Map<String, Object> usuario  // 5. Extrae datos del cuerpo
) {
    // Lógica del endpoint
    return ResponseEntity.status(201).body(respuesta);
}
```

---

## 🎯 Resumen de Anotaciones por Categoría

### **Spring Boot (Funcionalidad):**
- `@RestController` - Define la clase como controlador
- `@RequestMapping` - Ruta base de la clase
- `@PostMapping`, `@GetMapping`, `@PutMapping`, `@DeleteMapping` - Método HTTP
- `@PathVariable` - Extraer valores de la URL
- `@RequestBody` - Extraer datos del cuerpo de la petición

### **OpenAPI (Documentación):**
- `@Tag` - Agrupa endpoints en secciones
- `@Operation` - Describe qué hace el endpoint
- `@Parameter` - Documenta parámetros de entrada
- `@ApiResponses` - Documenta todas las respuestas posibles
- `@ApiResponse` - Documenta una respuesta específica
- `@Schema` - Define la estructura de los datos

---

## 🚀 Próximos Pasos

1. **Practica** creando endpoints simples
2. **Experimenta** con diferentes tipos de parámetros
3. **Documenta** cada endpoint que crees
4. **Prueba** tus endpoints desde Swagger UI
5. **Aprende** sobre validaciones y manejo de errores

---

## 📚 Recursos Adicionales

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Web MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [OpenAPI Specification](https://swagger.io/specification/)
- [SpringDoc OpenAPI](https://springdoc.org/)

---

**¡Recuerda: La práctica es la mejor manera de aprender! Crea endpoints, experimenta con las anotaciones y documenta todo lo que hagas.**
