package br.com.fintech.dominio.controller;

import java.util.Date;

public class Cartao {
    private int cartaoKey;
    private String nome;
    private Date validade;
    private double limite;
    private FormaPagamento formaPagamento;
    private Bandeira bandeira;
}
