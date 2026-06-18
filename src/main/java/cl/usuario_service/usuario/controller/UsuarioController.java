package cl.usuario_service.usuario.controller;

import cl.usuario_service.usuario.dto.UsuarioAdminResponseDTO;
import cl.usuario_service.usuario.dto.UsuarioRequestDTO;
import cl.usuario_service.usuario.dto.UsuarioResponseDTO;
import cl.usuario_service.usuario.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping({"/api/v1/usuarios", "/api/usuarios"})
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> crearUsuario(@Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
        UsuarioResponseDTO usuarioCreado = usuarioService.crearUsuario(usuarioRequestDTO);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Usuario creado exitosamente");
        respuesta.put("usuario", usuarioCreado);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listarTodo() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UsuarioResponseDTO> obtenerPorUsername(@PathVariable String username) {
        return ResponseEntity.ok(usuarioService.buscarPorUsername(username));
    }

    @GetMapping("/rol/{rol}")
    public ResponseEntity<List<UsuarioResponseDTO>> obtenerPorRol(@PathVariable String rol) {
        return ResponseEntity.ok(usuarioService.buscarPorRol(rol));
    }
    @GetMapping("/admin")
    public ResponseEntity<List<UsuarioAdminResponseDTO>> listarUsuariosAdmin(@RequestParam String rol) {
        return ResponseEntity.ok(usuarioService.listarUsuariosAdmin(rol));
    }
    @GetMapping("/admin/{id}")
    public ResponseEntity<UsuarioAdminResponseDTO> obtenerUsuarioAdmin(@PathVariable Long id,
                                                                        @RequestParam String rol) {
        return ResponseEntity.ok(usuarioService.buscarAdminPorId(id, rol));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.ok("Usuario eliminado exitosamente");
    }
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> actualizarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {

        UsuarioResponseDTO usuarioActualizado = usuarioService.actualizarUsuario(id, usuarioRequestDTO);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Usuario actualizado exitosamente");
        respuesta.put("usuario", usuarioActualizado);

        return ResponseEntity.ok(respuesta);
    }
}
