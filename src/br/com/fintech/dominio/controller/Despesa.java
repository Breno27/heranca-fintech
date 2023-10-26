package br.com.fintech.dominio.controller;

import java.util.Objects;

public class Despesa extends Transacao {
    private int codigoDespesa;
    private int codigoUsuario;
    private int codigoTipoDespesa;
    private double valorDespesa;
    private TipoDespesa tipoDespesa;

    public Despesa(double valor, String data, TipoDespesa tipoDespesa) {
        super.setValor(valor);
        super.setData(data);
        setTipoDespesa(tipoDespesa);
    }

    public Despesa(double valor, String data, TipoDespesa tipoDespesa, Cartao cartao) {
        super.setValor(valor);
        super.setData(data);
        setTipoDespesa(tipoDespesa);
        super.setCartao(cartao);
    }

    public Despesa(int codigoDespesa, int codigoUsuario, int codigoTipoDespesa, double valorDespesa) {
        this.codigoDespesa = codigoDespesa;
        this.codigoUsuario = codigoUsuario;
        this.codigoTipoDespesa = codigoTipoDespesa;
        this.valorDespesa = valorDespesa;
    }

    public void editarDespesa(Despesa despesa, double valor, String data, TipoDespesa tipoDespesa) {
        if (Objects.equals(despesa.getValor(), valor)
                && Objects.equals(despesa.getData(), data)
                && Objects.equals(despesa.getTipoDespesa(), tipoDespesa)) {
            return;
        }
        setValor(valor);
        setData(data);
        setTipoDespesa(tipoDespesa);
    }

    public String consultarDespesa() {
        return getTipoDespesa() + " - R$: " + getValor() + " - Dia: " + getData();
    }

    public TipoDespesa getTipoDespesa() {
        return tipoDespesa;
    }

    public void setTipoDespesa(TipoDespesa tipoDespesa) {
        this.tipoDespesa = tipoDespesa;
    }

    @Override
    public String toString() {
        return "Despesa{" +
                "codigoDespesa=" + codigoDespesa +
                ", codigoUsuario=" + codigoUsuario +
                ", codigoTipoDespesa=" + codigoTipoDespesa +
                ", valorDespesa=" + valorDespesa +
                ", tipoDespesa=" + tipoDespesa +
                '}';
    }
}
