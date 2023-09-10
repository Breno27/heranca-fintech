package br.com.fintech.dominio.controller;

import java.util.LinkedList;
import java.util.List;

public class Receita extends Transacao {
    private int receitaKey;
    private String fonte;
    private TipoRecebimento tipoRecebimento;
    private List<Receita> receitas = new LinkedList<>();

}
