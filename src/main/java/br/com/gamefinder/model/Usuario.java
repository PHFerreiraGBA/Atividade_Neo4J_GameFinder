package br.com.gamefinder.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

@Node("Usuario")
public class Usuario {
    @Id @GeneratedValue
    private Long id;
    private String username;
    private String nome;

    @Relationship(type = "JOGOU", direction = Relationship.Direction.OUTGOING)
    private List<Jogou> jogosJogados = new ArrayList<>();

    @Relationship(type = "QUER_JOGAR", direction = Relationship.Direction.OUTGOING)
    private List<Jogo> querJogar = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public List<Jogou> getJogosJogados() { return jogosJogados; }
    public void setJogosJogados(List<Jogou> jogosJogados) { this.jogosJogados = jogosJogados; }
    public List<Jogo> getQuerJogar() { return querJogar; }
    public void setQuerJogar(List<Jogo> querJogar) { this.querJogar = querJogar; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario usuario)) return false;
        return id != null && Objects.equals(id, usuario.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}