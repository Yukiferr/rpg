package com.example.projetojogo.model;

import com.example.projetojogo.enums.StatusBatalha;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Batalha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long jogadorId;
    private Long adversarioId;
    @Enumerated(EnumType.STRING)
    private StatusBatalha status;
    @ElementCollection
    private List<String> historicoAcoes = new ArrayList<>();

    public Batalha() {}
    public Batalha(Long jogadorId, Long adversarioId) {
        this.jogadorId = jogadorId;
        this.adversarioId = adversarioId;
        this.status = StatusBatalha.EM_ANDAMENTO;
        this.historicoAcoes.add("Batalha iniciada!");
    }

    public void adicionarAcao(String acao) {
        this.historicoAcoes.add(acao);
    }

    public Long getId() { return id; }
    public Long getJogadorId() { return jogadorId; }
    public Long getAdversarioId() { return adversarioId; }
    public StatusBatalha getStatus() { return status; }
    public void setStatus(StatusBatalha status) { this.status = status; }
    public List<String> getHistoricoAcoes() { return historicoAcoes; }
    public void setId(Long id) { this.id = id; }
    public void setJogadorId(Long jogadorId) { this.jogadorId = jogadorId; }
    public void setAdversarioId(Long adversarioId) { this.adversarioId = adversarioId; }
}
