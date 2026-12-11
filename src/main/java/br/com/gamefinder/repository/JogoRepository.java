package br.com.gamefinder.repository;

import java.util.List;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import br.com.gamefinder.model.Jogo;

public interface JogoRepository extends Neo4jRepository<Jogo, Long> {
    List<Jogo> findByTituloContainingIgnoreCase(String titulo);
}