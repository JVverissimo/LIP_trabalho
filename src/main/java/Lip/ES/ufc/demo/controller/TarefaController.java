package Lip.ES.ufc.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Lip.ES.ufc.demo.model.Tarefa;
import Lip.ES.ufc.demo.model.Usuario;
import Lip.ES.ufc.demo.model.StatusTarefa;
import Lip.ES.ufc.demo.model.Prioridade;
import Lip.ES.ufc.demo.services.ServicoTarefa;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

    private final ServicoTarefa servicoTarefa;

    // O Spring injeta automaticamente o serviço de tarefas
    public TarefaController(ServicoTarefa servicoTarefa) {
        this.servicoTarefa = servicoTarefa;
    }

    /**
     * Requisito 1: Cadastro de tarefas
     * URL: POST http://localhost:8080/api/tarefas/cadastrar
     */
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrarTarefa(@RequestBody NovaTarefaDTO request) {
        try {
            // Cria uma instância temporária do Usuário usando o ID enviado no JSON
            Usuario usuarioDono = new Usuario();
            usuarioDono.setId(request.getUsuarioId());

            Tarefa novaTarefa = servicoTarefa.cadastrarTarefa(
                request.getTitulo(),
                request.getDescricao(),
                request.getPrioridade(),
                request.getDataLimite(),
                usuarioDono
            );
            return ResponseEntity.ok(novaTarefa);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Requisito 2: Listagem de tarefas com filtros por Status (Pendentes, Concluídas, Atrasadas)
     * URL: GET http://localhost:8080/api/tarefas/usuario/{usuarioId}?filtro=TODAS
     */
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Tarefa>> listarTarefas(
            @PathVariable UUID usuarioId,
            @RequestParam(defaultValue = "TODAS") String filtro) {
        
        Usuario usuario = new Usuario();
        usuario.setId(usuarioId);

        // Aplica o filtro de listagem dinamicamente baseado no parâmetro da URL
        switch (filtro.toUpperCase()) {
            case "PENDENTES":
                return ResponseEntity.ok(servicoTarefa.listarPendentes(usuario));
            case "CONCLUIDAS":
                return ResponseEntity.ok(servicoTarefa.listarConcluidas(usuario));
            default:
                return ResponseEntity.ok(servicoTarefa.listarTodasPorUsuario(usuario));
        }
    }

    /**
     * Requisito 3: Atualização de status da tarefa
     * URL: PATCH http://localhost:8080/api/tarefas/{id}/status?novoStatus=CONCLUIDA
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> atualizarStatus(
            @PathVariable UUID id,
            @RequestParam StatusTarefa novoStatus) {
        try {
            servicoTarefa.atualizarStatus(id, novoStatus);
            return ResponseEntity.ok("Status da tarefa alterado com sucesso!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Requisito 4: Remoção de tarefas
     * URL: DELETE http://localhost:8080/api/tarefas/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> removerTarefa(@PathVariable UUID id) {
        try {
            servicoTarefa.removerTarefa(id);
            return ResponseEntity.ok("Tarefa removida com sucesso!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

// --- DTO (Data Transfer Object) para receber o JSON do corpo da requisição de cadastro ---

class NovaTarefaDTO {
    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private LocalDate dataLimite;
    private UUID usuarioId;

    // Getters e Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Prioridade getPrioridade() { return prioridade; }
    public void setPrioridade(Prioridade prioridade) { this.prioridade = prioridade; }
    public LocalDate getDataLimite() { return dataLimite; }
    public void setDataLimite(LocalDate dataLimite) { this.dataLimite = dataLimite; }
    public UUID getUsuarioId() { return usuarioId; }
    public void setUsuarioId(UUID usuarioId) { this.usuarioId = usuarioId; }
}