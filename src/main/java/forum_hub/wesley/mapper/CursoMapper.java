package forum_hub.wesley.mapper;

import forum_hub.wesley.dto.curso.CursoCreateDTO;
import forum_hub.wesley.dto.curso.CursoResponseDTO;
import forum_hub.wesley.models.Curso;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CursoMapper {

    @Mapping(target = "id", ignore = true)
    Curso toEntity(CursoCreateDTO dto);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "nome", target = "nome")
    @Mapping(source = "categoria", target = "categoria")
    CursoResponseDTO toResponseDTO(Curso entity);

}
