package br.com.gamefinder.repository;

import java.util.List;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import br.com.gamefinder.model.Genero;

public interface GeneroRepository extends Neo4jRepository<Genero, Long> {
    List<Genero> findByNomeContainingIgnoreCase(String nome);
}