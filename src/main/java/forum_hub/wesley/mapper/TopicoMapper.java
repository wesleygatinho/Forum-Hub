package forum_hub.wesley.mapper;

import forum_hub.wesley.dto.topico.TopicoCreateDTO;
import forum_hub.wesley.dto.topico.TopicoResponseDTO;
import forum_hub.wesley.models.Topico;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TopicoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "autor", ignore = true)
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "respostas", ignore = true)
    @Mapping(target = "curso", ignore = true)
    Topico toEntity(TopicoCreateDTO dto);

    @Mapping(source = "curso.id", target = "cursoId")
    @Mapping(source = "curso.nome", target = "cursoNome")
    @Mapping(source = "autor.nome", target = "autor")
    TopicoResponseDTO toResponseDTO(Topico entity);
}
