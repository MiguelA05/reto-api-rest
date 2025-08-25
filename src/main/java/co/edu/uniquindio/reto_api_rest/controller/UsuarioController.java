package co.edu.uniquindio.reto_api_rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Gestión de Usuarios", description = "Operaciones CRUD para la gestión de usuarios del sistema")
public class UsuarioController {

    // Simulación de base de datos en memoria
    private static final Map<String, Map<String, Object>> usuarios = new HashMap<>();

    @PostMapping("/registro")
    @Operation(
        summary = "Registrar nuevo usuario",
        description = "Crea un nuevo usuario en el sistema con la información proporcionada"
    )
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
    public ResponseEntity<Map<String, Object>> registrarUsuario(
        @Parameter(
            description = "Datos del usuario a registrar",
            required = true,
            schema = @Schema(example = "{\"nombre\":\"Juan Pérez\",\"email\":\"juan@email.com\",\"password\":\"123456\"}")
        )
        @RequestBody Map<String, Object> usuario
    ) {
        try {
            // Validaciones básicas
            if (!usuario.containsKey("email") || !usuario.containsKey("password") || !usuario.containsKey("nombre")) {
                Map<String, Object> error = new HashMap<>();
                error.put("error", "Faltan campos obligatorios: nombre, email, password");
                return ResponseEntity.badRequest().body(error);
            }

            String email = (String) usuario.get("email");
            if (usuarios.containsKey(email)) {
                Map<String, Object> error = new HashMap<>();
                error.put("error", "El usuario con este email ya existe");
                return ResponseEntity.badRequest().body(error);
            }

            // Crear usuario
            String id = UUID.randomUUID().toString();
            Map<String, Object> nuevoUsuario = new HashMap<>(usuario);
            nuevoUsuario.put("id", id);
            nuevoUsuario.put("activo", true);
            nuevoUsuario.put("fechaCreacion", java.time.LocalDateTime.now().toString());
            
            usuarios.put(email, nuevoUsuario);

            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Usuario registrado exitosamente");
            respuesta.put("id", id);
            respuesta.put("email", email);

            return ResponseEntity.status(201).body(respuesta);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Error interno del servidor: " + e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }

    @PostMapping("/login")
    @Operation(
        summary = "Iniciar sesión",
        description = "Autentica un usuario con email y password"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Login exitoso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Map.class)
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Credenciales inválidas"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        )
    })
    public ResponseEntity<Map<String, Object>> login(
        @Parameter(
            description = "Credenciales de acceso",
            required = true,
            schema = @Schema(example = "{\"email\":\"juan@email.com\",\"password\":\"123456\"}")
        )
        @RequestBody Map<String, Object> credenciales
    ) {
        if (!credenciales.containsKey("email") || !credenciales.containsKey("password")) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Email y password son obligatorios");
            return ResponseEntity.badRequest().body(error);
        }

        String email = (String) credenciales.get("email");
        String password = (String) credenciales.get("password");

        if (!usuarios.containsKey(email)) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Usuario no encontrado");
            return ResponseEntity.status(401).body(error);
        }

        Map<String, Object> usuario = usuarios.get(email);
        if (!password.equals(usuario.get("password"))) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Password incorrecto");
            return ResponseEntity.status(401).body(error);
        }

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Login exitoso");
        respuesta.put("usuario", usuario.get("nombre"));
        respuesta.put("email", email);
        respuesta.put("token", "jwt_token_simulado_" + UUID.randomUUID().toString());

        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtener usuario por ID",
        description = "Recupera la información de un usuario específico por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Usuario encontrado",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Map.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "ID inválido"
        )
    })
    public ResponseEntity<Map<String, Object>> obtenerUsuario(
        @Parameter(
            description = "ID único del usuario",
            required = true,
            example = "123e4567-e89b-12d3-a456-426614174000"
        )
        @PathVariable String id
    ) {
        for (Map<String, Object> usuario : usuarios.values()) {
            if (id.equals(usuario.get("id"))) {
                Map<String, Object> respuesta = new HashMap<>(usuario);
                respuesta.remove("password"); // No enviar password
                return ResponseEntity.ok(respuesta);
            }
        }

        Map<String, Object> error = new HashMap<>();
        error.put("error", "Usuario no encontrado");
        return ResponseEntity.status(404).body(error);
    }

    @GetMapping
    @Operation(
        summary = "Listar todos los usuarios",
        description = "Obtiene la lista de todos los usuarios registrados en el sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de usuarios obtenida exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Map.class)
            )
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    public ResponseEntity<Map<String, Object>> listarUsuarios() {
        try {
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("total", usuarios.size());
            respuesta.put("usuarios", usuarios.values().stream()
                .map(usuario -> {
                    Map<String, Object> u = new HashMap<>(usuario);
                    u.remove("password"); // No enviar passwords
                    return u;
                })
                .toList());
            
            return ResponseEntity.ok(respuesta);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Error al obtener usuarios: " + e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualizar usuario",
        description = "Modifica la información de un usuario existente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Usuario actualizado exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Map.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        )
    })
    public ResponseEntity<Map<String, Object>> actualizarUsuario(
        @Parameter(
            description = "ID único del usuario",
            required = true,
            example = "123e4567-e89b-12d3-a456-426614174000"
        )
        @PathVariable String id,
        @Parameter(
            description = "Datos actualizados del usuario",
            required = true
        )
        @RequestBody Map<String, Object> usuarioActualizado
    ) {
        // Buscar usuario por ID
        String emailEncontrado = null;
        for (Map.Entry<String, Map<String, Object>> entry : usuarios.entrySet()) {
            if (id.equals(entry.getValue().get("id"))) {
                emailEncontrado = entry.getKey();
                break;
            }
        }

        if (emailEncontrado == null) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Usuario no encontrado");
            return ResponseEntity.status(404).body(error);
        }

        // Actualizar usuario
        Map<String, Object> usuario = usuarios.get(emailEncontrado);
        usuario.putAll(usuarioActualizado);
        usuario.put("fechaActualizacion", java.time.LocalDateTime.now().toString());

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Usuario actualizado exitosamente");
        respuesta.put("id", id);

        return ResponseEntity.ok(respuesta);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Eliminar usuario",
        description = "Elimina un usuario del sistema (desactivación lógica)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Usuario eliminado exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Map.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "ID inválido"
        )
    })
    public ResponseEntity<Map<String, Object>> eliminarUsuario(
        @Parameter(
            description = "ID único del usuario",
            required = true,
            example = "123e4567-e89b-12d3-a456-426614174000"
        )
        @PathVariable String id
    ) {
        // Buscar usuario por ID
        String emailEncontrado = null;
        for (Map.Entry<String, Map<String, Object>> entry : usuarios.entrySet()) {
            if (id.equals(entry.getValue().get("id"))) {
                emailEncontrado = entry.getKey();
                break;
            }
        }

        if (emailEncontrado == null) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Usuario no encontrado");
            return ResponseEntity.status(404).body(error);
        }

        // Desactivar usuario (eliminación lógica)
        Map<String, Object> usuario = usuarios.get(emailEncontrado);
        usuario.put("activo", false);
        usuario.put("fechaEliminacion", java.time.LocalDateTime.now().toString());

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Usuario eliminado exitosamente");
        respuesta.put("id", id);

        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/{id}/recuperar-clave")
    @Operation(
        summary = "Recuperar contraseña",
        description = "Inicia el proceso de recuperación de contraseña para un usuario"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Proceso de recuperación iniciado",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Map.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "ID inválido"
        )
    })
    public ResponseEntity<Map<String, Object>> recuperarClave(
        @Parameter(
            description = "ID único del usuario",
            required = true,
            example = "123e4567-e89b-12d3-a456-426614174000"
        )
        @PathVariable String id
    ) {
        // Buscar usuario por ID
        String emailEncontrado = null;
        for (Map.Entry<String, Map<String, Object>> entry : usuarios.entrySet()) {
            if (id.equals(entry.getValue().get("id"))) {
                emailEncontrado = entry.getKey();
                break;
            }
        }

        if (emailEncontrado == null) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Usuario no encontrado");
            return ResponseEntity.status(404).body(error);
        }

        // Simular envío de email de recuperación
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Se ha enviado un email con instrucciones para recuperar tu contraseña");
        respuesta.put("id", id);
        respuesta.put("email", emailEncontrado);
        respuesta.put("tokenRecuperacion", "token_recuperacion_" + UUID.randomUUID().toString());

        return ResponseEntity.ok(respuesta);
    }
}
