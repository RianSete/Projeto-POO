package main.java.model.entity;

public class Pet implements Comparable<Pet> {
    private String nome;
    private String especie;
    private int statusIdade;
    private String nomeDono;

    public Pet(String nome, String especie, int idade, String nomeDono) {
        this.nome = nome;
        this.especie = especie;
        this.statusIdade = idade;
        this.nomeDono = nomeDono;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getIdade() {
        return statusIdade;
    }

    public void setIdade(int idade) {
        this.statusIdade = idade;
    }

    public String getNomeDono() {
        return nomeDono;
    }

    public void setNomeDono(String nomeDono) {
        this.nomeDono = nomeDono;
    }

    @Override
    public int compareTo(Pet outroPet) {
        return this.nome.compareToIgnoreCase(outroPet.getNome());
    }
}