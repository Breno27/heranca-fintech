package br.com.fintech.dominio.controller;

import javax.print.attribute.standard.PresentationDirection;
import java.util.Objects;

public class Despesa extends Transacao {
    public TipoDespesa getTipoDespesa() {
        return tipoDespesa;
    }

    public Despesa(double valor, String data, TipoDespesa tipoDespesa) {
        super.setValor(valor);
        super.setData(data);
        setTipoDespesa(tipoDespesa);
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

    public void setTipoDespesa(TipoDespesa tipoDespesa) {
        this.tipoDespesa = tipoDespesa;
    }

    private TipoDespesa tipoDespesa;

}
