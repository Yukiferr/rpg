package com.example.projetojogo.dto;
import com.example.projetojogo.enums.StatusBatalha;
import java.util.List;

public class ResultadoTurnoDTO {

    private Long batalhaId;
    private Long jogadorId;
    private Long adversarioId;
    private String nomeClasseJogador;
    private String nomeClasseAdversario;
    private StatusBatalha statusBatalha;
    private int vidaJogador;
    private int vidaAdversario;
    private List<String> historicoAcoes;
    private List<String> proximasAcoesPossiveis;

    public ResultadoTurnoDTO(Long batalhaId, Long jogadorId, Long adversarioId, String nomeClasseJogador, String nomeClasseAdversario,
                             StatusBatalha statusBatalha, int vidaJogador, int vidaAdversario, List<String> historicoAcoes, List<String> proximasAcoesPossiveis) {
        this.batalhaId = batalhaId;
        this.jogadorId = jogadorId;
        this.adversarioId = adversarioId;
        this.nomeClasseJogador = nomeClasseJogador;
        this.nomeClasseAdversario = nomeClasseAdversario;
        this.statusBatalha = statusBatalha;
        this.vidaJogador = vidaJogador;
        this.vidaAdversario = vidaAdversario;
        this.historicoAcoes = historicoAcoes;
        this.proximasAcoesPossiveis = proximasAcoesPossiveis;
    }

    public Long getBatalhaId() { return batalhaId; }
    public Long getJogadorId() { return jogadorId; }
    public Long getAdversarioId() { return adversarioId; }
    public String getNomeClasseJogador() { return nomeClasseJogador; }
    public String getNomeClasseAdversario() { return nomeClasseAdversario; }
    public StatusBatalha getStatusBatalha() { return statusBatalha; }
    public int getVidaJogador() { return vidaJogador; }
    public int getVidaAdversario() { return vidaAdversario; }
    public List<String> getHistoricoAcoes() { return historicoAcoes; }
    public List<String> getProximasAcoesPossiveis() { return proximasAcoesPossiveis; }
}