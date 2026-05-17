package cl.usuario_service.usuario.service;

import cl.usuario_service.usuario.dto.UsuarioAdminResponseDTO;
import cl.usuario_service.usuario.dto.UsuarioRequestDTO;
import cl.usuario_service.usuario.dto.UsuarioResponseDTO;
import cl.usuario_service.usuario.model.Usuario;
import cl.usuario_service.usuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Transactional
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<UsuarioResponseDTO> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(this::mapearADTO)
                .collect(Collectors.toList());
    }

    public UsuarioResponseDTO crearUsuario(UsuarioRequestDTO request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(request.getUsername());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(request.getPassword());
        usuario.setRol(request.getRol());

        Usuario guardado = usuarioRepository.save(usuario);
        return mapearADTO(guardado);
    }

    public UsuarioResponseDTO buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario con ID " + id + " no encontrado"));
        return mapearADTO(usuario);
    }

    public UsuarioResponseDTO buscarPorUsername(String username) {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return mapearADTO(usuario);
    }

    public List<UsuarioResponseDTO> buscarPorRol(String rol) {
        return usuarioRepository.findByRol(rol).stream()
                .map(this::mapearADTO)
                .collect(Collectors.toList());
    }

    public List<UsuarioAdminResponseDTO> listarUsuariosAdmin(String rol) {
        if (!"ADMIN".equalsIgnoreCase(rol)) {
            throw new RuntimeException("Solo el administrador puede ver las contraseñas");
        }

        return usuarioRepository.findAll().stream()
                .map(this::mapearAdminDTO)
                .collect(Collectors.toList());
    }

    public UsuarioAdminResponseDTO buscarAdminPorId(Long id, String rol) {
        if (!"ADMIN".equalsIgnoreCase(rol)) {
            throw new RuntimeException("Solo el administrador puede ver las contraseñas");
        }

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario con ID " + id + " no encontrado"));

        return mapearAdminDTO(usuario);
    }

    private UsuarioResponseDTO mapearADTO(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getUsername(),
                usuario.getEmail(),
                usuario.getRol()
        );
    }

    private UsuarioAdminResponseDTO mapearAdminDTO(Usuario usuario) {
        return new UsuarioAdminResponseDTO(
                usuario.getId(),
                usuario.getUsername(),
                usuario.getEmail(),
                usuario.getPassword(),
                usuario.getRol()
        );
    }
    public void eliminarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con ID: " + id);
        }

        usuarioRepository.deleteById(id);
    }
    public UsuarioResponseDTO actualizarUsuario(Long id, UsuarioRequestDTO usuarioRequestDTO) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

        usuario.setUsername(usuarioRequestDTO.getUsername());
        usuario.setEmail(usuarioRequestDTO.getEmail());
        usuario.setPassword(usuarioRequestDTO.getPassword());
        usuario.setRol(usuarioRequestDTO.getRol());

        Usuario usuarioActualizado = usuarioRepository.save(usuario);

        return new UsuarioResponseDTO(
                usuarioActualizado.getId(),
                usuarioActualizado.getUsername(),
                usuarioActualizado.getEmail(),
                usuarioActualizado.getRol()
        );
    }
}
