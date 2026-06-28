package Lip.ES.ufc.demo.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Lip.ES.ufc.demo.model.Tarefa;
import Lip.ES.ufc.demo.model.Usuario;

@Repository
public interface TarefaRepositorio extends JpaRepository<Tarefa, UUID> {
    // Método para listar as tarefas de um usuário específico
    List<Tarefa> findByUsuario(Usuario usuario);
}