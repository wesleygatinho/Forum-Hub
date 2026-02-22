package forum_hub.wesley.dto.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UsuarioCreateDTO {
    @NotBlank(message = "Campo 'NOME' não deve está em branco!")
    private String nome;

    @NotBlank(message = "Campo 'EMAIL' não deve está em branco ou deve ser valido!")
    @Email
    private String email;

    @NotBlank(message = "Campo 'SENHA' não deve está em branco!")
    private String senha;
}
