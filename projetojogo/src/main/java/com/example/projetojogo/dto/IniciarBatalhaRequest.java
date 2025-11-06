package com.example.projetojogo.dto;
import com.example.projetojogo.enums.ClassePersonagem;

public class IniciarBatalhaRequest {

    private ClassePersonagem classeEscolhida;

    public IniciarBatalhaRequest() {}

    public ClassePersonagem getClasseEscolhida() {
        return classeEscolhida;
    }

    public void setClasseEscolhida(ClassePersonagem classeEscolhida) {
        this.classeEscolhida = classeEscolhida;
    }
}