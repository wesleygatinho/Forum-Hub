package forum_hub.wesley.service;

import forum_hub.wesley.dto.topico.TopicoCreateDTO;
import forum_hub.wesley.dto.topico.TopicoResponseDTO;
import forum_hub.wesley.dto.topico.TopicoUpdateDTO;
import forum_hub.wesley.enums.StatusTopicoEnum;
import forum_hub.wesley.exception.ValidacaoException;
import forum_hub.wesley.mapper.TopicoMapper;
import forum_hub.wesley.models.Curso;
import forum_hub.wesley.models.Topico;
import forum_hub.wesley.models.Usuario;
import forum_hub.wesley.repository.CursoRepository;
import forum_hub.wesley.repository.TopicoRepository;
import forum_hub.wesley.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private TopicoMapper topicoMapper;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public TopicoResponseDTO criarTopicoService(TopicoCreateDTO topicoCreateDTO) {

        if (topicoRepository.existsByTituloAndMensagem(topicoCreateDTO.getTitulo(), topicoCreateDTO.getMensagem())) {
            throw new ValidacaoException("Já existe um topico com esse titulo e mensagem");
        }

        Topico topico = topicoMapper.toEntity(topicoCreateDTO);

        Curso curso = cursoRepository.findById(topicoCreateDTO.getCursoId())
                .orElseThrow(() -> new ValidacaoException(
                        "Curso com ID " + topicoCreateDTO.getCursoId() + " não encontrado."));

        String emailUsuarioLogado = SecurityContextHolder.getContext().getAuthentication().getName();

        Usuario autor = usuarioRepository.findByEmail(emailUsuarioLogado);
        if (autor == null) {
            throw new ValidacaoException("Usuário autenticado não encontrado no banco de dados.");
        }

        topico.setCurso(curso);
        topico.setAutor(autor);
        topico.setDataCriacao(LocalDateTime.now());
        topico.setStatus(StatusTopicoEnum.NAO_RESPONDIDO);

        Topico topicoSalvo = topicoRepository.save(topico);

        return topicoMapper.toResponseDTO(topicoSalvo);
    }

    public Page<TopicoResponseDTO> listarTodosTopicos(Pageable pageable) {
        return topicoRepository.findAll(pageable).map(topico -> topicoMapper.toResponseDTO(topico));
    }

    public TopicoResponseDTO listarTopicoPeloId(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Não existe um tópico com esse id."));

        return topicoMapper.toResponseDTO(topico);
    }

    public TopicoResponseDTO atualizarTopicoPeloId(Long id, TopicoUpdateDTO topicoUpdateDTO) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Não existe um tópico com esse id."));

        String emailUsuarioLogado = SecurityContextHolder.getContext().getAuthentication().getName();

        if (!topico.getAutor().getEmail().equals(emailUsuarioLogado)) {
            throw new ValidacaoException("Você não tem permissão para editar esse tópico.");
        }

        Curso curso = cursoRepository.findById(topicoUpdateDTO.getCursoId())
                .orElseThrow(() -> new ValidacaoException(
                        "Curso com ID " + topicoUpdateDTO.getCursoId() + " não encontrado."));

        topico.setTitulo(topicoUpdateDTO.getTitulo());
        topico.setMensagem(topicoUpdateDTO.getMensagem());
        topico.setCurso(curso);

        return topicoMapper.toResponseDTO(topico);
    }

    public void deletarTopicoPeloId(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Não existe um tópico com esse id."));

        String emailUsuarioLogado = SecurityContextHolder.getContext().getAuthentication().getName();

        if (!topico.getAutor().getEmail().equals(emailUsuarioLogado)) {
            throw new ValidacaoException("Você não tem permissão para deletar esse tópico.");
        }

        topicoRepository.delete(topico);
    }
}
