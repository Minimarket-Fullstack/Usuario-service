package cl.usuario_service.usuario.controller;

import cl.usuario_service.usuario.assemblers.UsuarioModelAssembler;
import cl.usuario_service.usuario.dto.UsuarioAdminResponseDTO;
import cl.usuario_service.usuario.dto.UsuarioRequestDTO;
import cl.usuario_service.usuario.dto.UsuarioResponseDTO;
import cl.usuario_service.usuario.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/v2/usuarios")
@Tag(name = "Usuarios HATEOAS", description = "Endpoints de usuarios con enlaces HATEOAS")
public class UsuarioControllerV2 {

    private final UsuarioService usuarioService;
    private final UsuarioModelAssembler assembler;

    public UsuarioControllerV2(UsuarioService usuarioService, UsuarioModelAssembler assembler) {
        this.usuarioService = usuarioService;
        this.assembler = assembler;
    }

    @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Crear usuario con HATEOAS")
    public ResponseEntity<Map<String, Object>> crearUsuario(@Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
        UsuarioResponseDTO usuarioCreado = usuarioService.crearUsuario(usuarioRequestDTO);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Usuario creado exitosamente");
        respuesta.put("usuario", assembler.toModel(usuarioCreado));

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Listar usuarios con HATEOAS")
    public CollectionModel<EntityModel<UsuarioResponseDTO>> listarTodo() {
        List<EntityModel<UsuarioResponseDTO>> usuarios = usuarioService.listarUsuarios().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());
        return CollectionModel.of(usuarios,
                linkTo(methodOn(UsuarioControllerV2.class).listarTodo()).withSelfRel());
    }

    @GetMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Obtener usuario por ID con HATEOAS")
    public EntityModel<UsuarioResponseDTO> obtenerPorId(@PathVariable Long id) {
        return assembler.toModel(usuarioService.buscarPorId(id));
    }

    @GetMapping(value = "/username/{username}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Obtener usuario por username con HATEOAS")
    public EntityModel<UsuarioResponseDTO> obtenerPorUsername(@PathVariable String username) {
        return assembler.toModel(usuarioService.buscarPorUsername(username));
    }

    @GetMapping(value = "/rol/{rol}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Listar usuarios por rol con HATEOAS")
    public CollectionModel<EntityModel<UsuarioResponseDTO>> obtenerPorRol(@PathVariable String rol) {
        List<EntityModel<UsuarioResponseDTO>> usuarios = usuarioService.buscarPorRol(rol).stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());
        return CollectionModel.of(usuarios,
                linkTo(methodOn(UsuarioControllerV2.class).obtenerPorRol(rol)).withSelfRel(),
                linkTo(methodOn(UsuarioControllerV2.class).listarTodo()).withRel("usuarios"));
    }

    @GetMapping(value = "/admin", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Listar usuarios admin con HATEOAS")
    public CollectionModel<EntityModel<UsuarioAdminResponseDTO>> listarUsuariosAdmin(@RequestParam String rol) {
        List<EntityModel<UsuarioAdminResponseDTO>> usuarios = usuarioService.listarUsuariosAdmin(rol).stream()
                .map(usuario -> EntityModel.of(usuario,
                        linkTo(methodOn(UsuarioControllerV2.class).obtenerUsuarioAdmin(usuario.getId(), rol)).withSelfRel()))
                .collect(Collectors.toList());

        return CollectionModel.of(usuarios,
                linkTo(methodOn(UsuarioControllerV2.class).listarUsuariosAdmin(rol)).withSelfRel(),
                linkTo(methodOn(UsuarioControllerV2.class).listarTodo()).withRel("usuarios"));
    }

    @GetMapping(value = "/admin/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Obtener usuario admin por ID con HATEOAS")
    public EntityModel<UsuarioAdminResponseDTO> obtenerUsuarioAdmin(@PathVariable Long id, @RequestParam String rol) {
        return EntityModel.of(usuarioService.buscarAdminPorId(id, rol),
                linkTo(methodOn(UsuarioControllerV2.class).obtenerUsuarioAdmin(id, rol)).withSelfRel(),
                linkTo(methodOn(UsuarioControllerV2.class).listarUsuariosAdmin(rol)).withRel("usuarios-admin"));
    }

    @DeleteMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Eliminar usuario")
    public ResponseEntity<String> eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.ok("Usuario eliminado exitosamente");
    }

    @PutMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Actualizar usuario con HATEOAS")
    public ResponseEntity<Map<String, Object>> actualizarUsuario(@PathVariable Long id,
                                                                 @Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
        UsuarioResponseDTO usuarioActualizado = usuarioService.actualizarUsuario(id, usuarioRequestDTO);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Usuario actualizado exitosamente");
        respuesta.put("usuario", assembler.toModel(usuarioActualizado));

        return ResponseEntity.ok(respuesta);
    }
}
