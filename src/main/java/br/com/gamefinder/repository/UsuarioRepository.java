package br.com.gamefinder.repository;

import java.util.List;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import br.com.gamefinder.model.Usuario;

public interface UsuarioRepository extends Neo4jRepository<Usuario, Long> {
    List<Usuario> findByNomeContainingIgnoreCaseOrUsernameContainingIgnoreCase(String nome, String username);
}