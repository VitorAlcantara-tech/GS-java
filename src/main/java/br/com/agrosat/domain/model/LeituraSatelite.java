package br.com.agrosat.domain.model;

public class LeituraSatelite {
    private double temperatura;
    private double umidadeSolo;
    private double indiceVegetacao;

    public LeituraSatelite(double temperatura, double umidadeSolo, double indiceVegetacao) {
        this.temperatura = temperatura;
        this.umidadeSolo = umidadeSolo;
        this.indiceVegetacao = indiceVegetacao;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getUmidadeSolo() {
        return umidadeSolo;
    }

    public double getIndiceVegetacao() {
        return indiceVegetacao;
    }
}