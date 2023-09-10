package br.com.fintech.dominio.controller;

import java.util.Objects;

public class Cartao {
    private String nome;
    private String validade;
    private double limite;
    private FormaPagamento formaPagamento;
    private Bandeira bandeira;


    public Cartao(String nome, String validade, double limite, FormaPagamento formaPagamento, Bandeira bandeira) {
        setNome(nome);
        setValidade(validade);
        setLimite(limite);
        setFormaPagamento(formaPagamento);
        setBandeira(bandeira);
    }

    public void editarCartao(Cartao cartao, String nome, String validade, double limite, FormaPagamento formaPagamento, Bandeira bandeira) {
        if (Objects.equals(cartao.nome, nome)
                && Objects.equals(cartao.validade, validade)
                && Objects.equals(cartao.limite, limite)
                && Objects.equals(cartao.formaPagamento, formaPagamento)
                && Objects.equals(cartao.bandeira, bandeira)) {
            return;
        }
        setNome(nome);
        setValidade(validade);
        setLimite(limite);
        setFormaPagamento(formaPagamento);
        setBandeira(bandeira);
    }

    public String consultarCartao() {
        return "Cartão: " + getNome()
                + "\nLimite: R$ " + getLimite()
                + "\nForma de pagamento: " + getFormaPagamento()
                + "\nBandeira: " + getBandeira();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getValidade() {
        return validade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Bandeira getBandeira() {
        return bandeira;
    }

    public void setBandeira(Bandeira bandeira) {
        this.bandeira = bandeira;
    }
}
