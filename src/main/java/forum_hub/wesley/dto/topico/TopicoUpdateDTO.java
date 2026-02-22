package forum_hub.wesley.dto.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TopicoUpdateDTO {

    @NotBlank(message = "Campo 'TITULO' não deve está em branco!")
    private String titulo;

    @NotBlank(message = "Campo 'MENSAGEM' não deve está em branco!")
    private String mensagem;

    @NotNull(message = "Campo 'CURSO_ID' é obrigatório!")
    private Long cursoId;

}
