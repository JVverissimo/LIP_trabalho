package Lip.ES.ufc.demo.services;

import org.springframework.stereotype.Service;

import Lip.ES.ufc.demo.model.Tarefa;
import Lip.ES.ufc.demo.model.Usuario;
import Lip.ES.ufc.demo.model.StatusTarefa;
import Lip.ES.ufc.demo.repositories.TarefaRepositorio;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ServicoRelatorio {

    private final TarefaRepositorio tarefaRepositorio;

    // Injeção de dependência do repositório de tarefas
    public ServicoRelatorio(TarefaRepositorio tarefaRepositorio) {
        this.tarefaRepositorio = tarefaRepositorio;
    }

    /**
     * Requisito: Número de tarefas concluídas por usuário
     */
    public int contarConcluidas(Usuario usuario) {
        return (int) tarefaRepositorio.findByUsuario(usuario).stream()
                .filter(t -> t.getStatus() == StatusTarefa.Concluida)
                .count();
    }

    /**
     * Requisito: Número de tarefas pendentes por usuário
     */
    public int contarPendentes(Usuario usuario) {
        return (int) tarefaRepositorio.findByUsuario(usuario).stream()
                .filter(t -> t.getStatus() == StatusTarefa.Pendente)
                .count();
    }

    /**
     * Requisito: Quantidade de tarefas concluídas por dia
     * Agrupa as tarefas concluídas do usuário pela data de conclusão.
     */
    public Map<LocalDate, Integer> concluidasPorDia(Usuario usuario) {
        List<Tarefa> todasAsTarefas = tarefaRepositorio.findByUsuario(usuario);

        return todasAsTarefas.stream()
                // Filtra apenas as que estão concluídas e possuem a data de conclusão preenchida
                .filter(t -> t.getStatus() == StatusTarefa.Concluida && t.getDataConclusao() != null)
                // Agrupa por dataConclusao somando como Integer para bater com o diagrama de classes
                .collect(Collectors.groupingBy(
                        Tarefa::getDataConclusao, 
                        Collectors.summingInt(e -> 1)
                ));
    }
}