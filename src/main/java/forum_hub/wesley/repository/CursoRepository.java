package forum_hub.wesley.repository;

import forum_hub.wesley.models.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    boolean existsByNome(String nome);

    

}
