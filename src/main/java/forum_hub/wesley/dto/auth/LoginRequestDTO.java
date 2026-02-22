package forum_hub.wesley.dto.auth;

import lombok.Data;

@Data
public class LoginRequestDTO {
    private String email;
    private String senha;
}