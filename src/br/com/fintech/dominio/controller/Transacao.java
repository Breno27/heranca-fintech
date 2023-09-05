package br.com.fintech.dominio.controller;

import java.util.Date;

public abstract class Transacao implements Manipulavel{

    /* essa classe transação implementa a interface manipulavel,
     porém ela é uma classe abstrata e que é mãe de receita e despesa,
     podendo passar a obrigação da implementação da interface para as classes filhas,
     assim também passei paras as filhas terem ID e não a mão */

    private double valor;
    private Date data;
    private String descricao;

}
