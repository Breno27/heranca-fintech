package br.com.fintech.dominio.controller;

import java.util.List;

public class Receita extends Transacao {
    private int receitaKey;
    private String fonte;
    private TipoRecebimento tipoRecebimento;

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
