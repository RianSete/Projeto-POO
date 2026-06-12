package main.java.model.entity;

import java.time.LocalDate;

public class Servico {
    private String nomePet;
    private TipoServico tipo;
    private LocalDate data;

    public Servico(String nomePet, TipoServico tipo, LocalDate data) {
        this.nomePet = nomePet;
        this.tipo = tipo;
        this.data = data;
    }

    public String getNomePet() { return nomePet; }
    public TipoServico getTipo() { return tipo; }
    public LocalDate getData() { return data; }
}