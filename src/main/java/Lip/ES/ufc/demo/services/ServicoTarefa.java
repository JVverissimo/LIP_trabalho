package Lip.ES.ufc.demo.services;

import org.springframework.stereotype.Service;
import Lip.ES.ufc.demo.model.Tarefa;
import Lip.ES.ufc.demo.model.Usuario;
import Lip.ES.ufc.demo.model.StatusTarefa;
import Lip.ES.ufc.demo.model.Prioridade;
import Lip.ES.ufc.demo.repositories.TarefaRepositorio;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ServicoTarefa {

    private final TarefaRepositorio tarefaRepositorio;

    // Injeção de dependência do repositório de tarefas
    public ServicoTarefa(TarefaRepositorio tarefaRepositorio) {
        this.tarefaRepositorio = tarefaRepositorio;
    }

    /**
     * Requisito 1: Cadastrar nova tarefa vinculada a um usuário
     */
    public Tarefa cadastrarTarefa(String titulo, String descricao, Prioridade prioridade, LocalDate dataLimite, Usuario usuario) {
        Tarefa novaTarefa = new Tarefa();
        novaTarefa.setTitulo(titulo);
        novaTarefa.setDescricao(descricao);
        novaTarefa.setPrioridade(prioridade);
        novaTarefa.setDataLimite(dataLimite);
        novaTarefa.setStatus(StatusTarefa.Pendente); // Toda tarefa nasce pendente
        novaTarefa.setUsuario(usuario); // Vincula a tarefa ao usuário dono da conta

        return tarefaRepositorio.save(novaTarefa);
    }

    /**
     * Requisito 2: Listar TODAS as tarefas de um usuário específico
     */
    public List<Tarefa> listarTodasPorUsuario(Usuario usuario) {
        return tarefaRepositorio.findByUsuario(usuario);
    }

    /**
     * Requisito 2 (Filtro): Listar tarefas PENDENTES do usuário
     */
    public List<Tarefa> listarPendentes(Usuario usuario) {
        return tarefaRepositorio.findByUsuario(usuario).stream()
                .filter(t -> t.getStatus() == StatusTarefa.Pendente)
                .collect(Collectors.toList());
    }

    /**
     * Requisito 2 (Filtro): Listar tarefas CONCLUÍDAS do usuário
     */
    public List<Tarefa> listarConcluidas(Usuario usuario) {
        return tarefaRepositorio.findByUsuario(usuario).stream()
                .filter(t -> t.getStatus() == StatusTarefa.Concluida)
                .collect(Collectors.toList());
    }

    
     // Requisito 3: Atualizar status da tarefa (Pendente, Em Andamento, Concluída)
    public void atualizarStatus(UUID id, StatusTarefa novoStatus) {
        Tarefa tarefa = tarefaRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com o ID: " + id));

        // Executa a regra interna de mudança e definição de data de conclusão se aplicável
        tarefa.alterarStatus(novoStatus);

        tarefaRepositorio.save(tarefa);
    }

    /**
     * Requisito 4: Remoção de tarefas
     */
    public void removerTarefa(UUID id) {
        if (!tarefaRepositorio.existsById(id)) {
            throw new RuntimeException("Impossível remover: Tarefa não encontrada.");
        }
        tarefaRepositorio.deleteById(id);
    }
}