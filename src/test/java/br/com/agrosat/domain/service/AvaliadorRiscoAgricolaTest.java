package br.com.agrosat.domain.service;

import br.com.agrosat.domain.model.Alerta;
import br.com.agrosat.domain.model.AlertaSeca;
import br.com.agrosat.domain.model.AlertaVegetacao;
import br.com.agrosat.domain.model.LeituraSatelite;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AvaliadorRiscoAgricolaTest {

    private final AvaliadorRiscoAgricola avaliador =
            new AvaliadorRiscoAgricola();

    @Test
    void deveGerarAlertaDeSeca() {

        LeituraSatelite leitura =
                new LeituraSatelite(38, 20, 70);

        Alerta alerta = avaliador.avaliar(leitura);

        assertInstanceOf(AlertaSeca.class, alerta);
    }

    @Test
    void deveGerarAlertaVegetacao() {

        LeituraSatelite leitura =
                new LeituraSatelite(25, 60, 30);

        Alerta alerta = avaliador.avaliar(leitura);

        assertInstanceOf(AlertaVegetacao.class, alerta);
    }

    @Test
    void deveRetornarCondicaoEstavel() {

        LeituraSatelite leitura =
                new LeituraSatelite(25, 70, 80);

        Alerta alerta = avaliador.avaliar(leitura);

        assertNotNull(alerta);
    }
}