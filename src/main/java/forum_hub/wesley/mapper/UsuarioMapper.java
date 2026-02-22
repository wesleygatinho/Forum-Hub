package forum_hub.wesley.mapper;

import forum_hub.wesley.dto.usuario.UsuarioCreateDTO;
import forum_hub.wesley.dto.usuario.UsuarioResponseDTO;
import forum_hub.wesley.models.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    Usuario toEntity(UsuarioCreateDTO dto);

    UsuarioResponseDTO toResponseDTO(Usuario entity);
}
