package br.com.agrosat.domain.model;

public class Plantacao extends EntidadeBase {
    private String nome;
    private String cultura;
    private double areaHectares;

    public Plantacao(Long id, String nome, String cultura, double areaHectares) {
        this.id = id;
        this.nome = nome;
        this.cultura = cultura;
        this.areaHectares = areaHectares;
    }

    public String getNome() {
        return nome;
    }

    public String getCultura() {
        return cultura;
    }

    public double getAreaHectares() {
        return areaHectares;
    }

    public void atualizar(String nome, String cultura, double areaHectares) {
        this.nome = nome;
        this.cultura = cultura;
        this.areaHectares = areaHectares;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome: " + nome +
                " | Cultura: " + cultura +
                " | Área: " + areaHectares + " ha";
    }
}