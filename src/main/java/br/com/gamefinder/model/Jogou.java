package br.com.gamefinder.model;

import java.time.LocalDate;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;

@RelationshipProperties
public class Jogou {
    @Id @GeneratedValue
    private Long id;

    private Double nota;
    private String review;
    private String status;
    private LocalDate data;

    @TargetNode
    private Jogo jogo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }
    public String getReview() { return review; }
    public void setReview(String review) { this.review = review; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public Jogo getJogo() { return jogo; }
    public void setJogo(Jogo jogo) { this.jogo = jogo; }
}