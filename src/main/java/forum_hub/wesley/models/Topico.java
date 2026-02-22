package forum_hub.wesley.models;

import forum_hub.wesley.enums.StatusTopicoEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Table(name = "topicos")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
//@EqualsAndHashCode(of = "id")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "TITULO")
    private String titulo;

    @Column(name = "MENSAGEM")
    private String mensagem;

    @Column(name = "DATA_CRIACAO")
    private LocalDateTime dataCriacao;

    @Column(name = "STATUS")
    @Enumerated(EnumType.STRING)
    private StatusTopicoEnum status;

    @ManyToOne
    @JoinColumn(name = "AUTOR_ID")
    private Usuario autor;

    @ManyToOne
    @JoinColumn(name = "CURSO_ID")
    private Curso curso;

    @OneToMany(mappedBy = "topico")
    private List<Resposta> respostas;

}
