package cl.usuario_service.usuario.config;

import cl.usuario_service.usuario.model.Usuario;
import cl.usuario_service.usuario.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;

    public DataInitializer(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void run(String... args) {

        crearUsuarioSiNoExiste("admin", "admin@minimarket.cl", "admin123", "ADMIN");
        crearUsuarioSiNoExiste("admin2", "admin2@minimarket.cl", "admin234", "ADMIN");

        crearUsuarioSiNoExiste("vendedor", "vendedor@minimarket.cl", "vendedor123", "VENDEDOR");
        crearUsuarioSiNoExiste("vendedor2", "vendedor2@minimarket.cl", "vendedor234", "VENDEDOR");
        crearUsuarioSiNoExiste("vendedor3", "vendedor3@minimarket.cl", "vendedor345", "VENDEDOR");
        crearUsuarioSiNoExiste("vendedor4", "vendedor4@minimarket.cl", "vendedor456", "VENDEDOR");
        crearUsuarioSiNoExiste("vendedor5", "vendedor5@minimarket.cl", "vendedor567", "VENDEDOR");

        System.out.println("DataInitializer ejecutado correctamente.");
    }

    private void crearUsuarioSiNoExiste(String username, String email, String password, String rol) {

        if (!usuarioRepository.existsByUsername(username)) {
            Usuario usuario = new Usuario();
            usuario.setUsername(username);
            usuario.setEmail(email);
            usuario.setPassword(password);
            usuario.setRol(rol);

            usuarioRepository.save(usuario);

            System.out.println("Usuario creado: " + username + " | Rol: " + rol);
        } else {
            System.out.println("El usuario ya existe: " + username);
        }
    }
}