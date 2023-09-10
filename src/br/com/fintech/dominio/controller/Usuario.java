package br.com.fintech.dominio.controller;

import java.util.Objects;

public class Usuario {
    private String nome;
    private String email;
    private String senha;
    private Meta meta;
    private Receita receita;
    private Despesa despesa;
    private Cartao cartao;

    public Usuario(String nome, String email, String senha) {
        setNome(nome);
        setEmail(email);
        setSenha(senha);
    }

    public void editarPerfil(Usuario usuario, String nome, String email, String senha) {
        if (Objects.equals(usuario.getNome(), nome)
                && Objects.equals(usuario.getEmail(), email)
                && Objects.equals(usuario.getSenha(), senha)) {
            return;
        }
        setNome(nome);
        setEmail(email);
        setSenha(senha);
    }

    public Receita getReceita() {
        return receita;
    }

    public void setReceita(Receita receita) {
        this.receita = receita;
    }

    public Despesa getDespesa() {
        return despesa;
    }

    public void setDespesa(Despesa despesa) {
        this.despesa = despesa;
    }

    public Cartao getCartao() {
        return cartao;
    }

    public void setCartao(Cartao cartao) {
        this.cartao = cartao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getSenha() {
        return senha;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public Meta getMeta() {
        return meta;
    }
}
