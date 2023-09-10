package br.com.fintech.testes;

import br.com.fintech.dominio.controller.*;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        //classe main para teste
        //crie no mínimo dois objetos

        Usuario usuario = new Usuario("breno", "breno@breno.com", "senha123");

        usuario.setMeta(new Meta("PC Gamer", 5000));

        System.out.println(usuario.getMeta().consultarMeta());

        System.out.println("-------------------------------------------");

        usuario.setReceita(new Receita(3500, "12/03/2023", TipoRecebimento.SALARIO));

        System.out.println(usuario.getReceita().consultarReceita());

        System.out.println("-------------------------------------------");

        usuario.setDespesa(new Despesa(720, "05/05/2023", TipoDespesa.FACULDADE));
        System.out.println(usuario.getDespesa().consultarDespesa());


        System.out.println("-------------------------------------------");

        Cartao cartao = new Cartao("Nubank", "12/30", 10500, FormaPagamento.CREDITO, Bandeira.MASTERCARD);
        System.out.println(cartao.consultarCartao());

    }
}
