package br.com.agrosat.domain.model;

public class AlertaSeca extends Alerta {

    public AlertaSeca(String mensagem) {
        super(mensagem);
    }

    @Override
    public String classificar() {
        return "ALERTA DE SECA - RISCO ALTO: " + mensagem;
    }
}