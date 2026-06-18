import cl.usuario_service.usuario.dto.UsuarioRequestDTO;
import cl.usuario_service.usuario.dto.UsuarioResponseDTO;
import cl.usuario_service.usuario.model.Usuario;
import cl.usuario_service.usuario.repository.UsuarioRepository;
import cl.usuario_service.usuario.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceMockitoTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void listarUsuarios_deberiaRetornarUsuarios() {
        Usuario usuario = new Usuario(1L, "admin", "admin@test.cl", "admin123", "ADMIN");
        when(usuarioRepository.findAll()).thenReturn(List.of(usuario));

        List<UsuarioResponseDTO> resultado = usuarioService.listarUsuarios();

        assertEquals(1, resultado.size());
        assertEquals("admin", resultado.get(0).getUsername());
        verify(usuarioRepository).findAll();
    }

    @Test
    void crearUsuario_deberiaGuardarUsuario() {
        UsuarioRequestDTO request = new UsuarioRequestDTO();
        request.setUsername("vendedor");
        request.setEmail("vendedor@test.cl");
        request.setPassword("vendedor123");
        request.setRol("VENDEDOR");
        Usuario guardado = new Usuario(1L, "vendedor", "vendedor@test.cl", "vendedor123", "VENDEDOR");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(guardado);

        UsuarioResponseDTO resultado = usuarioService.crearUsuario(request);

        assertEquals("vendedor", resultado.getUsername());
        assertEquals("VENDEDOR", resultado.getRol());
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void buscarPorId_deberiaRetornarUsuario() {
        Usuario usuario = new Usuario(1L, "admin", "admin@test.cl", "admin123", "ADMIN");
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        UsuarioResponseDTO resultado = usuarioService.buscarPorId(1L);

        assertEquals("admin", resultado.getUsername());
        verify(usuarioRepository).findById(1L);
    }

@Test
    void crearUsuario_deberiaLanzarExcepcionSiEmailExiste() {
        UsuarioRequestDTO request = new UsuarioRequestDTO();
        request.setUsername("admin");
        request.setEmail("admin@test.cl");
        request.setPassword("admin123");
        request.setRol("ADMIN");
        when(usuarioRepository.existsByEmail("admin@test.cl")).thenReturn(true);

        assertThrows(RuntimeException.class, () -> usuarioService.crearUsuario(request));
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void buscarPorId_deberiaLanzarExcepcionSiNoExiste() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> usuarioService.buscarPorId(99L));
        verify(usuarioRepository).findById(99L);
    }

    @Test
    void buscarPorRol_deberiaRetornarUsuariosDelRol() {
        Usuario usuario = new Usuario(1L, "vendedor", "vendedor@test.cl", "vendedor123", "VENDEDOR");
        when(usuarioRepository.findByRol("VENDEDOR")).thenReturn(List.of(usuario));

        List<UsuarioResponseDTO> resultado = usuarioService.buscarPorRol("VENDEDOR");

        assertEquals(1, resultado.size());
        assertEquals("VENDEDOR", resultado.get(0).getRol());
        verify(usuarioRepository).findByRol("VENDEDOR");
    }

    @Test
    void eliminarUsuario_deberiaEliminarSiExiste() {
        when(usuarioRepository.existsById(1L)).thenReturn(true);

        usuarioService.eliminarUsuario(1L);

        verify(usuarioRepository).deleteById(1L);
    }

    @Test
    void actualizarUsuario_deberiaModificarUsuario() {
        Usuario usuario = new Usuario(1L, "admin", "admin@test.cl", "admin123", "ADMIN");
        UsuarioRequestDTO request = new UsuarioRequestDTO();
        request.setUsername("nuevo");
        request.setEmail("nuevo@test.cl");
        request.setPassword("nuevo123");
        request.setRol("VENDEDOR");
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        UsuarioResponseDTO resultado = usuarioService.actualizarUsuario(1L, request);

        assertEquals("nuevo", resultado.getUsername());
        assertEquals("VENDEDOR", resultado.getRol());
        verify(usuarioRepository).save(usuario);
    }
}
