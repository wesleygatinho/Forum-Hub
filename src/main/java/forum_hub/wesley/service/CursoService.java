package forum_hub.wesley.service;

import forum_hub.wesley.dto.curso.CursoCreateDTO;
import forum_hub.wesley.dto.curso.CursoResponseDTO;
import forum_hub.wesley.exception.ValidacaoException;
import forum_hub.wesley.mapper.CursoMapper;
import forum_hub.wesley.models.Curso;
import forum_hub.wesley.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private CursoMapper cursoMapper;

    public CursoResponseDTO cadastroCurso(CursoCreateDTO cursoCreateDTO) {

        if (cursoRepository.existsByNome(cursoCreateDTO.getNome())) {
            throw new ValidacaoException("Já existe um curso cadastrado com esse nome.");
        }

        Curso curso = cursoMapper.toEntity(cursoCreateDTO);

        // String emailUsuarioLogado =
        // SecurityContextHolder.getContext().getAuthentication().getName();

        // Usuario autor = cursoRepository.findByEmail(emailUsuarioLogado);
        // if (autor == null) {
        // throw new ValidacaoException("Usuário autenticado não encontrado no banco de
        // dados.");
        // }

        Curso cursoSalvo = cursoRepository.save(curso);
        return cursoMapper.toResponseDTO(cursoSalvo);

    }

}
