package Lip.ES.ufc.demo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuario")
@Data // Gera automaticamente Getters, Setters, toString, equals e hashCode
@NoArgsConstructor // Gera o construtor vazio exigido pelo JPA
@AllArgsConstructor // Gera um construtor com todos os atributos
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_user") // Mapeia exatamente o nome da PK no modelo físico do PDF
    private UUID id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true) // Garante que não haverá emails duplicados
    private String email;

    @Column(nullable = false)
    private String senha;

    // Relacionamento 1:N (Um usuário tem muitas tarefas)
    // O 'mappedBy' aponta para o atributo 'usuario' que estará na classe Tarefa
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tarefa> tarefas = new ArrayList<>();

    
}