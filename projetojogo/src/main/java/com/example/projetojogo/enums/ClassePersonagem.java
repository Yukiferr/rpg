package com.example.projetojogo.enums;

public enum ClassePersonagem {
    GUERREIRO(100, 15, 10, 5, 0.8),
    MAGO(80, 25, 5, 10, 0.7),
    ARQUEIRO(90, 20, 5, 7, 0.9);

    public int vidaBase;
    public int ataqueBase;
    public int defesaBase;
    public int curaBase;
    public double taxaSucesso;

    ClassePersonagem(int vidaBase, int ataqueBase, int defesaBase, int curaBase, double taxaSucesso) {
        this.vidaBase = vidaBase;
        this.ataqueBase = ataqueBase;
        this.defesaBase = defesaBase;
        this.curaBase = curaBase;
        this.taxaSucesso = taxaSucesso;
    }

    public static ClassePersonagem sortearAdversario() {
        ClassePersonagem[] classes = ClassePersonagem.values();
        int index = (int) (Math.random() * classes.length);
        return classes[index];
    }
}