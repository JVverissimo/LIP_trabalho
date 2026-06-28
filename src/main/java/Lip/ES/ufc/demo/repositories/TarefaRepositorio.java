package Lip.ES.ufc.demo.repositories;

import models.Tarefa;
import models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface TarefaRepositorio extends JpaRepository<Tarefa, UUID> {
    // Método para listar as tarefas de um usuário específico
    List<Tarefa> findByUsuario(Usuario usuario);
}