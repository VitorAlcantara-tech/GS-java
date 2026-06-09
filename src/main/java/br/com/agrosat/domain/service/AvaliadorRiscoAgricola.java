package br.com.agrosat.domain.service;

import br.com.agrosat.domain.model.Alerta;
import br.com.agrosat.domain.model.AlertaSeca;
import br.com.agrosat.domain.model.AlertaVegetacao;
import br.com.agrosat.domain.model.LeituraSatelite;

public class AvaliadorRiscoAgricola {

    public Alerta avaliar(LeituraSatelite leitura) {
        if (leitura.getUmidadeSolo() < 30 && leitura.getTemperatura() > 35) {
            return new AlertaSeca("Solo com baixa umidade e temperatura elevada.");
        }

        if (leitura.getIndiceVegetacao() < 40) {
            return new AlertaVegetacao("Índice de vegetação abaixo do ideal.");
        }

        return new AlertaVegetacao("Plantação em condição estável.");
    }
}