package br.com.fintech.dominio.controller;

import java.util.Objects;

public class Usuario {
    private int userKey;
    private String nome;
    private String email;
    private String senha;
    private Meta meta;

    public Usuario(String nome, String email, String senha) {
        setNome(nome);
        setEmail(email);
        setSenha(senha);
    }

    public void editarPerfil(Usuario usuario, String nome, String email, String senha) {
        if(Objects.equals(usuario.nome, nome) && Objects.equals(usuario.email, email) && Objects.equals(usuario.senha, senha)){
            return;
        }
        setNome(nome);
        setEmail(email);
        setSenha(senha);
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

    public void setMeta(Meta meta) {
        this.meta = meta;
    }

    public int getUserKey() {
        return userKey;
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
