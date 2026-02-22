package forum_hub.wesley.service;

import forum_hub.wesley.dto.usuario.UsuarioCreateDTO;
import forum_hub.wesley.dto.usuario.UsuarioResponseDTO;
import forum_hub.wesley.exception.ValidacaoException;
import forum_hub.wesley.mapper.UsuarioMapper;
import forum_hub.wesley.models.Usuario;
import forum_hub.wesley.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioResponseDTO criarUsuario(UsuarioCreateDTO usuarioCreateDTO) {

        if (usuarioRepository.existsByEmail(usuarioCreateDTO.getEmail())) {
            throw new ValidacaoException("Este email já está em uso!");
        }

        Usuario usuario = usuarioMapper.toEntity(usuarioCreateDTO);
        String senhaCriptografada = passwordEncoder.encode(usuarioCreateDTO.getSenha());
        usuario.setSenha(senhaCriptografada);

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        return usuarioMapper.toResponseDTO(usuarioSalvo);

    }

}
