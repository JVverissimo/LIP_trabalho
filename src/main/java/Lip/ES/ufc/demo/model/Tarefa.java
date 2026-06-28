package Lip.ES.ufc.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "tarefa")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String titulo;
    private String descricao;

    // Isto diz ao JPA para salvar no banco como uma String ("BAIXA", "MEDIA", "ALTA")
    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    // Isto salva no banco como ("PENDENTE", "EM_ANDAMENTO", "CONCLUIDA")
    @Enumerated(EnumType.STRING)
    private StatusTarefa status;

    private LocalDate dataLimite;
    private LocalDate dataConclusao;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Usuario usuario;

    // Getters, Setters e Métodos de negócio...
}