package forum_hub.wesley.dto.curso;

import forum_hub.wesley.enums.CategoriaCursoEnum;

public record CursoResponseDTO (
        Long id,
        String nome,
        CategoriaCursoEnum categoria
) {}
