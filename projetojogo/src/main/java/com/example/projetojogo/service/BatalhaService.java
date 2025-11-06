package com.example.projetojogo.service;

import com.example.projetojogo.dto.ResultadoTurnoDTO;
import com.example.projetojogo.enums.Acao;
import com.example.projetojogo.enums.ClassePersonagem;
import com.example.projetojogo.enums.StatusBatalha;
import com.example.projetojogo.model.Batalha;
import com.example.projetojogo.model.Personagem;
import com.example.projetojogo.repository.BatalhaRepository;
import com.example.projetojogo.repository.PersonagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class BatalhaService {

    @Autowired
    private PersonagemRepository personagemRepository;
    @Autowired
    private BatalhaRepository batalhaRepository;
    private Random random = new Random();

    public boolean sucessoAcao(double taxaSucesso) {
        return random.nextDouble() < taxaSucesso;
    }

    public String atacar(Personagem atacante, Personagem alvo) {
        String log;

        if (sucessoAcao(atacante.getTaxaSucesso())) {
            int danoBruto = atacante.getAtaqueBase() - alvo.getDefesaBase();

            alvo.aplicarDano(danoBruto);
            log = String.format("Turno: %s (%s) atacou e causou %d de dano em %s.",
                    atacante.getNome(), atacante.getClasse(), danoBruto, alvo.getNome());
        } else {
            log = String.format("Turno: %s (%s) errou o ataque. (Taxa de Sucesso: %.0f%%)",
                    atacante.getNome(), atacante.getClasse(), atacante.getTaxaSucesso() * 100);
        }

        atacante.setPodeCurar(true);
        return log;
    }

    public String curar(Personagem personagem) {
        int curaAplicada = 0;
        String log;

        if (sucessoAcao(personagem.getTaxaSucesso())) {
            curaAplicada = personagem.getCuraBase();
            personagem.aplicarCura(curaAplicada);
            log = String.format("Turno: %s (%s) curou-se em %d pontos de vidaBase. Vida Atual: %d.",
                    personagem.getNome(), personagem.getClasse(), curaAplicada, personagem.getVidaAtual());
        } else {
            log = String.format("Turno: %s (%s) falhou ao curar. (Taxa de Sucesso: %.0f%%)",
                    personagem.getNome(), personagem.getClasse(), personagem.getTaxaSucesso() * 100);
        }

        personagem.setPodeCurar(false);
        return log;
    }

    public Acao escolherAcaoAdversario(Personagem adversario) {
        double vidaPercentual = (double) adversario.getVidaAtual() / adversario.getClasse().vidaBase;

        if (vidaPercentual < 0.30 && adversario.isPodeCurar()) {
            return Acao.CURAR;
        } else {
            return Acao.ATACAR;
        }
    }

    public ResultadoTurnoDTO iniciarBatalha(ClassePersonagem classeEscolhida) {
        ClassePersonagem classeAdversaria = ClassePersonagem.sortearAdversario();
        Personagem jogador = new Personagem("Jogador", classeEscolhida);
        Personagem adversario = new Personagem("Adversário", classeAdversaria);

        jogador = personagemRepository.save(jogador);
        adversario = personagemRepository.save(adversario);

        Batalha batalha = new Batalha(jogador.getId(), adversario.getId());
        batalha.adicionarAcao(String.format("Jogador escolheu %s. Oponente: %s.", classeEscolhida, classeAdversaria));
        batalha = batalhaRepository.save(batalha);

        return mapearResultado(batalha, jogador, adversario);
    }

    public ResultadoTurnoDTO processarTurno(Long batalhaId, Long jogadorId, Acao acaoJogador) {
        //Validações
        Batalha batalha = batalhaRepository.findById(batalhaId)
                .orElseThrow(() -> new RuntimeException("Batalha não encontrada."));
        if (batalha.getStatus() != StatusBatalha.EM_ANDAMENTO) {
            throw new IllegalStateException("O jogo já terminou: " + batalha.getStatus());
        }
        Personagem jogador = personagemRepository.findById(batalha.getJogadorId())
                .orElseThrow(() -> new RuntimeException("Personagem do Jogador não encontrado."));
        Personagem adversario = personagemRepository.findById(batalha.getAdversarioId())
                .orElseThrow(() -> new RuntimeException("Personagem do Adversário não encontrado."));

        if (!jogador.getId().equals(jogadorId)) {
            throw new IllegalArgumentException("ID do Jogador inválido para esta batalha.");
        }

        realizarAcao(jogador, adversario, acaoJogador, batalha);

        if (fimDeJogo(batalha, jogador, adversario)) {
            personagemRepository.saveAll(List.of(jogador, adversario));
            batalhaRepository.save(batalha);
            return mapearResultado(batalha, jogador, adversario);
        }

        Acao acaoAdversario = escolherAcaoAdversario(adversario);
        realizarAcao(adversario, jogador, acaoAdversario, batalha);

        fimDeJogo(batalha, jogador, adversario);

        personagemRepository.saveAll(List.of(jogador, adversario));
        batalhaRepository.save(batalha);

        return mapearResultado(batalha, jogador, adversario);
    }

    public void realizarAcao(Personagem atacante, Personagem alvo, Acao acao, Batalha batalha) {
        String historico = "";

        if (acao == Acao.ATACAR) {
            historico = atacar(atacante, alvo);
        } else if (acao == Acao.CURAR) {
            if (!atacante.isPodeCurar()) {
                String erroCurar = String.format("%s não é permitido curar duas vezes seguidas.",
                        atacante.getNome());

                if (atacante.getNome().equals("Jogador")) {
                    throw new IllegalArgumentException(erroCurar);
                } else {
                    batalha.adicionarAcao(erroCurar);
                    historico = atacar(atacante, alvo);
                }
            } else {
                historico = curar(atacante);
            }
        }
        batalha.adicionarAcao(historico);
    }

    public boolean fimDeJogo(Batalha batalha, Personagem jogador, Personagem adversario) {
        if (jogador.getVidaAtual() <= 0) {
            batalha.setStatus(StatusBatalha.DERROTA_JOGADOR);
            batalha.adicionarAcao("FIM DE JOGO: Você PERDEY!");
            return true;
        }
        if (adversario.getVidaAtual() <= 0) {
            batalha.setStatus(StatusBatalha.VITORIA_JOGADOR);
            batalha.adicionarAcao("FIM DE JOGO: Você VENCEU!");
            return true;
        }
        return false;
    }

    public ResultadoTurnoDTO mapearResultado(Batalha batalha, Personagem jogador, Personagem adversario) {

        List<String> acoesPossiveis = List.of();

        if (batalha.getStatus() == StatusBatalha.EM_ANDAMENTO) {
            if (jogador.isPodeCurar()) {
                acoesPossiveis = List.of(Acao.ATACAR.name(), Acao.CURAR.name());
            } else {
                acoesPossiveis = List.of(Acao.ATACAR.name());
            }
        }

        return new ResultadoTurnoDTO(
                batalha.getId(),
                jogador.getId(),
                adversario.getId(),
                jogador.getClasse().name(),
                adversario.getClasse().name(),
                batalha.getStatus(),
                jogador.getVidaAtual(),
                adversario.getVidaAtual(),
                batalha.getHistoricoAcoes(),
                acoesPossiveis
        );
    }

    public List<Personagem> listarTodosPersonagens() {
        return personagemRepository.findAll();
    }

    public List<Batalha> listarTodasBatalhas() {
        return batalhaRepository.findAll();
    }
}
