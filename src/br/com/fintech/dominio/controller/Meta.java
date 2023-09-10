package br.com.fintech.dominio.controller;

import java.util.Objects;

public class Meta {
    private String tipo;
    private double valor;
    private String descricao;

    public Meta(String tipo, double valor, String descricao) {
        setTipo(tipo);
        setValor(valor);
        setDescricao(descricao);
    }

    public void editarMeta(Meta meta, String tipo, double valor, String descricao) {
        if(Objects.equals(meta.tipo, tipo) && Objects.equals(meta.valor, valor) && Objects.equals(meta.descricao, descricao)){
            return;
        }
        setTipo(tipo);
        setValor(valor);
        setDescricao(descricao);
    }

    public void excluirMeta(Meta meta) {
        setTipo(null);
        setValor(0);
        setDescricao(null);
    }

    public String getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
