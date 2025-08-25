# Implementación de Swagger en Reto API REST

## Descripción
Este proyecto ha sido configurado con Swagger/OpenAPI 3 para documentar automáticamente la API REST.

## Dependencias Agregadas
- `springdoc-openapi-starter-webmvc-ui`: Implementación de OpenAPI 3 para Spring Boot 3.x

## Configuración

### 1. Dependencia en pom.xml
```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.3.0</version>
</dependency>
```

### 2. Clase de Configuración
La clase `SwaggerConfig.java` en el paquete `config` contiene la configuración personalizada de OpenAPI.

### 3. Configuración en application.properties
```properties
# Configuración de Swagger/OpenAPI
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operationsSorter=method
springdoc.swagger-ui.tagsSorter=alpha
springdoc.swagger-ui.tryItOutEnabled=true
springdoc.swagger-ui.requestSnippetsEnabled=true
springdoc.swagger-ui.responseSnippetsEnabled=true
```

## URLs de Acceso

Una vez que ejecutes la aplicación:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs
- **OpenAPI YAML**: http://localhost:8080/api-docs.yaml

## Anotaciones de Swagger

### Anotaciones Principales

#### @Tag
Define el nombre y descripción de un controlador:
```java
@Tag(name = "Nombre del Controlador", description = "Descripción del controlador")
```

#### @Operation
Documenta un endpoint específico:
```java
@Operation(
    summary = "Resumen corto",
    description = "Descripción detallada del endpoint"
)
```

#### @Parameter
Documenta parámetros de entrada:
```java
@Parameter(
    description = "Descripción del parámetro",
    required = true,
    example = "valor_ejemplo"
)
```

#### @ApiResponses
Define las posibles respuestas del endpoint:
```java
@ApiResponses(value = {
    @ApiResponse(
        responseCode = "200",
        description = "Operación exitosa",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = MiClase.class)
        )
    ),
    @ApiResponse(
        responseCode = "400",
        description = "Datos inválidos"
    )
})
```

#### @Schema
Define el esquema de datos:
```java
@Schema(implementation = MiClase.class)
```

## Ejemplo de Uso

El controlador `EjemploController.java` muestra cómo usar todas las anotaciones de Swagger:

1. **GET /api/ejemplo/saludo** - Endpoint con parámetro de consulta
2. **POST /api/ejemplo/datos** - Endpoint con cuerpo de petición
3. **GET /api/ejemplo/estado** - Endpoint simple

## Personalización

### Cambiar la Información de la API
Edita la clase `SwaggerConfig.java` para modificar:
- Título de la API
- Descripción
- Información de contacto
- Licencia
- Servidores disponibles

### Cambiar la Configuración de Swagger UI
Modifica las propiedades en `application.properties`:
- `springdoc.swagger-ui.path`: Ruta de acceso a Swagger UI
- `springdoc.swagger-ui.operationsSorter`: Ordenamiento de operaciones
- `springdoc.swagger-ui.tagsSorter`: Ordenamiento de tags

## Ventajas de esta Implementación

1. **Documentación Automática**: La documentación se genera automáticamente desde el código
2. **Interfaz Interactiva**: Swagger UI permite probar los endpoints directamente
3. **OpenAPI 3**: Compatible con la especificación más reciente
4. **Spring Boot 3**: Optimizado para la versión más reciente de Spring Boot
5. **Personalizable**: Fácil de configurar y personalizar

## Próximos Pasos

1. Ejecuta la aplicación con `mvn spring-boot:run`
2. Accede a http://localhost:8080/swagger-ui.html
3. Explora la documentación generada
4. Prueba los endpoints desde la interfaz de Swagger
5. Documenta tus propios controladores usando las anotaciones mostradas

## Notas Importantes

- Esta implementación es compatible con Spring Boot 3.x y Java 21
- La documentación se actualiza automáticamente al modificar el código
- Puedes deshabilitar Swagger en producción modificando la configuración
- Las anotaciones de Swagger no afectan el rendimiento de la aplicación
