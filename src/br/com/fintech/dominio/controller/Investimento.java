package br.com.fintech.dominio.controller;

public class Investimento {
    private int codigoInvestimento;
    private int codigoUsuario;
    private String descricaoInvestimento;
    private double valorInvestido;
    private double rendimento;

    public Investimento(int codigoInvestimento, int codigoUsuario, String descricaoInvestimento, double valorInvestido, double rendimento) {
        this.codigoInvestimento = codigoInvestimento;
        this.codigoUsuario = codigoUsuario;
        this.descricaoInvestimento = descricaoInvestimento;
        this.valorInvestido = valorInvestido;
        this.rendimento = rendimento;
    }

    public void setDescricaoInvestimento(String descricaoInvestimento) {
        this.descricaoInvestimento = descricaoInvestimento;
    }

    public void setValorInvestido(int valorInvestido) {
        this.valorInvestido = valorInvestido;
    }

    public void setRendimento(int rendimento) {
        this.rendimento = rendimento;
    }

    public String getDescricaoInvestimento() {
        return descricaoInvestimento;
    }

    public double getValorInvestido() {
        return valorInvestido;
    }

    public double getRendimento() {
        return rendimento;
    }

    @Override
    public String toString() {
        return "Investimento{" +
                "codigoInvestimento=" + codigoInvestimento +
                ", codigoUsuario=" + codigoUsuario +
                ", descricaoInvestimento='" + descricaoInvestimento + '\'' +
                ", valorInvestido=" + valorInvestido +
                ", rendimento=" + rendimento +
                '}';
    }
}
