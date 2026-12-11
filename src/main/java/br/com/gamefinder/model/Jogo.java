package br.com.gamefinder.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

@Node("Jogo")
public class Jogo {
    @Id @GeneratedValue
    private Long id;
    private Integer appId;
    private String titulo;
    private Integer ano;

    @Relationship(type = "TEM_GENERO", direction = Relationship.Direction.OUTGOING)
    private List<Genero> generos = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getAppId() { return appId; }
    public void setAppId(Integer appId) { this.appId = appId; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }
    public List<Genero> getGeneros() { return generos; }
    public void setGeneros(List<Genero> generos) { this.generos = generos; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Jogo jogo)) return false;
        return id != null && Objects.equals(id, jogo.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}