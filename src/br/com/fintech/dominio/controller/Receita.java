package br.com.fintech.dominio.controller;

import java.util.Objects;

public class Receita extends Transacao {
    private int codigoRecebimento;
    private int codigoUsuario;
    private int codigoTipoRecebimento;
    private double valorRecebimento;
    private TipoRecebimento tipoRecebimento;

    public Receita(double valor, String data, TipoRecebimento tipoRecebimento) {
        super.setValor(valor);
        super.setData(data);
        setTipoRecebimento(tipoRecebimento);
    }

    public Receita(double valor, String data, TipoRecebimento tipoRecebimento, Cartao cartao) {
        super.setValor(valor);
        super.setData(data);
        setTipoRecebimento(tipoRecebimento);
        super.setCartao(cartao);
    }

    public Receita(int codigoRecebimento, int codigoUsuario, int codigoTipoRecebimento, double valorRecebimento) {
        this.codigoRecebimento = codigoRecebimento;
        this.codigoUsuario = codigoUsuario;
        this.codigoTipoRecebimento = codigoTipoRecebimento;
        this.valorRecebimento = valorRecebimento;
    }

    public void editarReceita(Receita receita, double valor, String data, TipoRecebimento tipoRecebimento) {
        if (Objects.equals(receita.getValor(), valor)
                && Objects.equals(receita.getData(), data)
                && Objects.equals(receita.getTipoRecebimento(), tipoRecebimento)) {
            return;
        }
        setValor(valor);
        setData(data);
        setTipoRecebimento(tipoRecebimento);
    }

    public String consultarReceita(){
        return getTipoRecebimento() + " - R$: " + getValor() + " - Dia: " + getData();
    }

    public TipoRecebimento getTipoRecebimento() {
        return tipoRecebimento;
    }

    public void setTipoRecebimento(TipoRecebimento tipoRecebimento) {
        this.tipoRecebimento = tipoRecebimento;
    }

    @Override
    public String toString() {
        return "Receita{" +
                "codigoRecebimento=" + codigoRecebimento +
                ", codigoUsuario=" + codigoUsuario +
                ", codigoTipoRecebimento=" + codigoTipoRecebimento +
                ", valorRecebimento=" + valorRecebimento +
                ", tipoRecebimento=" + tipoRecebimento +
                '}';
    }
}
