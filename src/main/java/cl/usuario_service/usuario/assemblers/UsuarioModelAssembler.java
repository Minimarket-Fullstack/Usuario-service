package cl.usuario_service.usuario.assemblers;

import cl.usuario_service.usuario.controller.UsuarioControllerV2;
import cl.usuario_service.usuario.dto.UsuarioResponseDTO;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class UsuarioModelAssembler implements RepresentationModelAssembler<UsuarioResponseDTO, EntityModel<UsuarioResponseDTO>> {

    @Override
    public EntityModel<UsuarioResponseDTO> toModel(UsuarioResponseDTO usuario) {
        return EntityModel.of(usuario,
                linkTo(methodOn(UsuarioControllerV2.class).obtenerPorId(usuario.getId())).withSelfRel(),
                linkTo(methodOn(UsuarioControllerV2.class).listarTodo()).withRel("usuarios"),
                linkTo(methodOn(UsuarioControllerV2.class).obtenerPorUsername(usuario.getUsername())).withRel("usuario-por-username"),
                linkTo(methodOn(UsuarioControllerV2.class).obtenerPorRol(usuario.getRol())).withRel("usuarios-por-rol"));
    }
}
