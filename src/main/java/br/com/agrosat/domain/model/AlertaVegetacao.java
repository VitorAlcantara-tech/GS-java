package br.com.agrosat.domain.model;

public class AlertaVegetacao extends Alerta {

    public AlertaVegetacao(String mensagem) {
        super(mensagem);
    }

    @Override
    public String classificar() {
        return "ALERTA DE VEGETAÇÃO - RISCO MÉDIO: " + mensagem;
    }
}