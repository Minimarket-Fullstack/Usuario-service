package cl.usuario_service.usuario.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioAdminResponseDTO {
    private Long id;
    private String username;
    private String email;
    private String password;
    private String rol;
}
