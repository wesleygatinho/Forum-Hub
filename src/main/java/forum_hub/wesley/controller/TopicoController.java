package forum_hub.wesley.controller;

import forum_hub.wesley.dto.topico.TopicoCreateDTO;
import forum_hub.wesley.dto.topico.TopicoResponseDTO;
import forum_hub.wesley.dto.topico.TopicoUpdateDTO;
import forum_hub.wesley.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    @Transactional
    public ResponseEntity<TopicoResponseDTO> criarTopico(@Valid @RequestBody TopicoCreateDTO topicoCreateDTO) {
        TopicoResponseDTO topicoResponse = topicoService.criarTopicoService(topicoCreateDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(topicoResponse);
    }

    @GetMapping
    public ResponseEntity<Page<TopicoResponseDTO>> listarTopicos(
            @PageableDefault(size = 10, direction = Sort.Direction.ASC) Pageable pageable) {
        Page<TopicoResponseDTO> topicos = topicoService.listarTodosTopicos(pageable);
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> getTopico(@PathVariable("id") Long id) {
        TopicoResponseDTO topicoPeloId = topicoService.listarTopicoPeloId(id);

        return ResponseEntity.ok(topicoPeloId);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicoResponseDTO> atualizarTopico(@PathVariable("id") Long id,
            @Valid @RequestBody TopicoUpdateDTO topicoUpdateDTO) {
        TopicoResponseDTO topicoAtualizado = topicoService.atualizarTopicoPeloId(id, topicoUpdateDTO);
        return ResponseEntity.ok(topicoAtualizado);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> deletarTopico(@PathVariable("id") Long id) {
        topicoService.deletarTopicoPeloId(id);
        return ResponseEntity.noContent().build();
    }
}
