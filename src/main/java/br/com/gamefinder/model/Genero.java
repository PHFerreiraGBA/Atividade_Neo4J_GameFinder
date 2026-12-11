package br.com.gamefinder.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

@Node("Genero")
public class Genero {
    @Id @GeneratedValue
    private Long id;
    private String nome;
    private String descricao;

    @Relationship(type = "TEM_GENERO", direction = Relationship.Direction.INCOMING)
    private List<Jogo> jogos = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public List<Jogo> getJogos() { return jogos; }
    public void setJogos(List<Jogo> jogos) { this.jogos = jogos; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Genero genero)) return false;
        return id != null && Objects.equals(id, genero.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}