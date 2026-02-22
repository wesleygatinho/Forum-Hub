package forum_hub.wesley.models;

import forum_hub.wesley.enums.CategoriaCursoEnum;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "cursos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "NOME")
    private String nome;

    @Column(name = "CATEGORIA")
    @Enumerated(EnumType.STRING)
    private CategoriaCursoEnum categoria;

    @OneToMany(mappedBy = "curso")
    private List<Topico> topicos;
}
