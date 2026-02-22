package forum_hub.wesley.controller;

import forum_hub.wesley.dto.curso.CursoCreateDTO;
import forum_hub.wesley.dto.curso.CursoResponseDTO;
import forum_hub.wesley.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/curso")
public class CursoController {


    @Autowired
    private CursoService cursoService;

    @PostMapping
    @Transactional
    public ResponseEntity<CursoResponseDTO> cadastrarCurso(@Valid @RequestBody CursoCreateDTO cursoCreateDTO) {
        CursoResponseDTO cursoRegistrado = cursoService.cadastroCurso(cursoCreateDTO);

        return new ResponseEntity<>(cursoRegistrado, HttpStatus.CREATED);

    }
}
