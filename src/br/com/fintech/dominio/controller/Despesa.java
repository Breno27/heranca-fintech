package br.com.fintech.dominio.controller;

import javax.print.attribute.standard.PresentationDirection;
import java.util.Objects;

public class Despesa extends Transacao {
    private TipoDespesa tipoDespesa;
    private Cartao cartao;

    public TipoDespesa getTipoDespesa() {
        return tipoDespesa;
    }

    public Despesa(double valor, String data, TipoDespesa tipoDespesa) {
        super.setValor(valor);
        super.setData(data);
        setTipoDespesa(tipoDespesa);
    }

    public Despesa(double valor, String data, TipoDespesa tipoDespesa, Cartao cartao) {
        super.setValor(valor);
        super.setData(data);
        setTipoDespesa(tipoDespesa);
        setCartao(cartao);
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
        return getTipoDespesa() + " R$: " + getValor() + " Dia: " + getData();
    }

    public Cartao getCartao() {
        return cartao;
    }

    public void setCartao(Cartao cartao) {
        this.cartao = cartao;
    }

    public void setTipoDespesa(TipoDespesa tipoDespesa) {
        this.tipoDespesa = tipoDespesa;
    }

}
