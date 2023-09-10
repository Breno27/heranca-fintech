package br.com.fintech.dominio.controller;

import java.util.Objects;

public class Receita extends Transacao {
    private TipoRecebimento tipoRecebimento;
    private Cartao cartao;

    public Receita(double valor, String data, TipoRecebimento tipoRecebimento) {
        super.setValor(valor);
        super.setData(data);
        setTipoRecebimento(tipoRecebimento);
    }

    public Receita(double valor, String data, TipoRecebimento tipoRecebimento, Cartao cartao) {
        super.setValor(valor);
        super.setData(data);
        setTipoRecebimento(tipoRecebimento);
        setCartao(cartao);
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
        return getTipoRecebimento() + " R$: " + getValor() + " Dia: " + getData();
    }

    public Cartao getCartao() {
        return cartao;
    }

    public void setCartao(Cartao cartao) {
        this.cartao = cartao;
    }

    public TipoRecebimento getTipoRecebimento() {
        return tipoRecebimento;
    }

    public void setTipoRecebimento(TipoRecebimento tipoRecebimento) {
        this.tipoRecebimento = tipoRecebimento;
    }
}
