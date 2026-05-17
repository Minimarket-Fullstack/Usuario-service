package cl.usuario_service.usuario.repository;

import cl.usuario_service.usuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);

    List<Usuario> findByRol(String rol);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}
