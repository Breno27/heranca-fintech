package br.com.fintech.dominio.controller;

import java.util.List;

public class Despesa extends Transacao {
    private int depesaKey;
    private String categoria;
    private TipoDespesa tipoDespesa;

    @Override
    public void adicionar() {
    }

    @Override
    public void editar() {

    }

    @Override
    public boolean excluir() {
        return false;
    }

    @Override
    public List consultar() {
        return null;
    }
}
