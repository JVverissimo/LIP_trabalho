package Lip.ES.ufc.demo.services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import Lip.ES.ufc.demo.model.Usuario;
import Lip.ES.ufc.demo.repositories.UsuarioRepositorio;
import java.util.Optional;

@Service
public class ServicoUsuario {

    private final UsuarioRepositorio usuarioRepositorio;
    private final BCryptPasswordEncoder passwordEncoder;

    // O Spring injeta automaticamente o repositório e o codificador de senhas
    public ServicoUsuario(UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    /**
     * Requisito: Cadastrar Usuário
     * Recebe os dados, verifica se o e-mail já existe, criptografa a senha e salva.
     */
    public Usuario cadastrarUsuario(String nome, String email, String senha) {
        // Regra de segurança: impede e-mails duplicados no sistema
        Optional<Usuario> usuarioExistente = usuarioRepositorio.findByEmail(email);
        if (usuarioExistente.isPresent()) {
            throw new RuntimeException("Este e-mail já está cadastrado no sistema!");
        }

        // Criptografa a senha antes de mandar para o banco de dados
        senha = criptografarSenha(senha);

        // Cria a nova instância da entidade Usuario
        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(nome);
        novoUsuario.setEmail(email);
        novoUsuario.setSenha(senha);

        // Salva e retorna o usuário persistido com o UUID gerado
        return usuarioRepositorio.save(novoUsuario);
    }

    /**
     * Requisito: Efetuar Login
     * Verifica se o e-mail existe e se a senha digitada bate com a criptografada do banco.
     */
    public Usuario login(String email, String senha) {
        // 1. Busca o usuário pelo e-mail
        Usuario usuario = usuarioRepositorio.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o e-mail fornecido."));

        // 2. Compara a senha digitada com a senha criptografada que está no PostgreSQL
        // O BCrypt não descriptografa a senha; ele aplica o algoritmo na senha digitada e compara os hashes.
        if (!passwordEncoder.matches(senha, usuario.getSenha())) {
            throw new RuntimeException("Senha incorreta! Acesso negado.");
        }

        // Se passar por tudo, o login é válido e retorna o usuário logado
        return usuario;
    }

    /**
     * Método auxiliar exigido no diagrama de classes para criptografia.
     */
    public String criptografarSenha(String senha) {
        return passwordEncoder.encode(senha);
    }
}