package com.example.projetoAciclo2MatheusAlmeida.dto;

public class MensagemDTO {
    private String texto;

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    @Override
    public String toString() {
        return "MensagemDTO{texto='" + texto + "'}";
    }
}