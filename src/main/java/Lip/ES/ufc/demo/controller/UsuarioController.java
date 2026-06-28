package Lip.ES.ufc.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Lip.ES.ufc.demo.model.Usuario;
import Lip.ES.ufc.demo.services.ServicoUsuario;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final ServicoUsuario servicoUsuario;

    public UsuarioController(ServicoUsuario servicoUsuario) {
        this.servicoUsuario = servicoUsuario;
    }

    /**
     * Requisito: Cadastro de usuários (Item 6)
     * URL: POST http://localhost:8080/api/usuarios/cadastrar
     */
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody UsuarioCadastroDTO request) {
        try {
            Usuario novoUsuario = servicoUsuario.cadastrarUsuario(
                request.getNome(), 
                request.getEmail(), 
                request.getSenha()
            );
            return ResponseEntity.ok(novoUsuario);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Requisito: Efetuar Login (Item 7)
     * URL: POST http://localhost:8080/api/usuarios/login
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioLoginDTO request) {
        try {
            Usuario usuarioLogado = servicoUsuario.login(request.getEmail(), request.getSenha());
            return ResponseEntity.ok(usuarioLogado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}

// --- DTOs auxiliares para mapear o corpo das requisições JSON ---

class UsuarioCadastroDTO {
    private String nome;
    private String email;
    private String senha;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}

class UsuarioLoginDTO {
    private String email;
    private String senha;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}