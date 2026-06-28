package Lip.ES.ufc.demo.repositories;

import Lip.ES.ufc.demo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, UUID> {
    // Método para buscar pelo e-mail (conforme o requisito de Login)
    Optional<Usuario> findByEmail(String email);
}