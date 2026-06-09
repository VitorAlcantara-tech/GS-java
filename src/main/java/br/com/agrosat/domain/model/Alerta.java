package br.com.agrosat.domain.model;

public abstract class Alerta {
    protected String mensagem;

    public Alerta(String mensagem) {
        this.mensagem = mensagem;
    }

    public abstract String classificar();

    public String getMensagem() {
        return mensagem;
    }
}