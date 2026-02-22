package forum_hub.wesley.dto.topico;

import forum_hub.wesley.enums.StatusTopicoEnum;

import java.time.LocalDateTime;

public record TopicoResponseDTO(
                Long id,
                String titulo,
                String mensagem,
                LocalDateTime dataCriacao,
                StatusTopicoEnum status,
                String autor,
                Long cursoId,
                String cursoNome) {
}
