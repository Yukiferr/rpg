package com.example.projetojogo.dto;
import com.example.projetojogo.enums.Acao;

public class TurnoRequest {
    private Long batalhaId;
    private Long jogadorId;
    private Acao acao;

    public TurnoRequest() {}

    public Long getBatalhaId() {
        return batalhaId;
    }
    public Long getJogadorId() {
        return jogadorId;
    }
    public Acao getAcao() {
        return acao;
    }

    public void setBatalhaId(Long batalhaId) { this.batalhaId = batalhaId; }
    public void setJogadorId(Long jogadorId) { this.jogadorId = jogadorId; }
    public void setAcao(Acao acao) { this.acao = acao; }
}
