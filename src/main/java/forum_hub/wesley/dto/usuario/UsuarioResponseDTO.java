package forum_hub.wesley.dto.usuario;


public record UsuarioResponseDTO (
        Long id,
        String nome,
        String email,
        String senha
) {}
