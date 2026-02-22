package forum_hub.wesley.dto.curso;

import forum_hub.wesley.enums.CategoriaCursoEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CursoCreateDTO {

    @NotBlank(message = "Campo 'NOME' não deve está em branco!")
    private String nome;

    @NotNull(message = "Campo 'CATEGORIA' não deve está em branco!")
    private CategoriaCursoEnum categoria;
}
