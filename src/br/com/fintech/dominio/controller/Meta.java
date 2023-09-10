package br.com.fintech.dominio.controller;

import java.util.Objects;

public class Meta {
    private double valor;
    private String descricao;

    public Meta(String descricao, double valor) {
        setDescricao(descricao);
        setValor(valor);
    }

    public void editarMeta(Meta meta, String descricao, double valor) {
        if (Objects.equals(meta.descricao, descricao) && Objects.equals(meta.valor, valor)) {
            return;
        }
        setDescricao(descricao);
        setValor(valor);
    }

    public String consultarMeta() {
        return getDescricao() + " R$ " + getValor();
    }

    public double getValor() {
        return valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
