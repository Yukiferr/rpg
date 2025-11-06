package com.example.projetojogo.model;

import com.example.projetojogo.enums.ClassePersonagem;
import jakarta.persistence.*;

@Entity
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Enumerated(EnumType.STRING)
    private ClassePersonagem classe;
    private int vidaAtual;
    private boolean podeCurar;

    public Personagem() {}

    public Personagem(String nome, ClassePersonagem classe) {
        this.nome = nome;
        this.classe = classe;
        this.vidaAtual = classe.vidaBase;
        this.podeCurar = true;
    }

    public void aplicarDano(int dano) {
        this.vidaAtual -= dano;
        if (this.vidaAtual < 0) {
            this.vidaAtual = 0;
        }
    }

    public void aplicarCura(int cura) {
        this.vidaAtual += cura;
        if (this.vidaAtual > this.classe.vidaBase) {
            this.vidaAtual = this.classe.vidaBase;
        }
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public ClassePersonagem getClasse() { return classe; }
    public int getVidaAtual() { return vidaAtual; }
    public int getAtaqueBase() { return classe.ataqueBase; }
    public int getDefesaBase() { return classe.defesaBase; }
    public double getTaxaSucesso() { return classe.taxaSucesso; }
    public int getCuraBase() { return classe.curaBase; }
    public boolean isPodeCurar() { return podeCurar; }
    public void setPodeCurar(boolean podeCurar) { this.podeCurar = podeCurar; }
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setClasse(ClassePersonagem classe) { this.classe = classe; }
    public void setVidaAtual(int vidaAtual) { this.vidaAtual = vidaAtual; }
}