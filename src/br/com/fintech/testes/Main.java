package br.com.fintech.testes;

import br.com.fintech.dominio.controller.*;

import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("fulano da silva", "fulano@teste.com", "SuperSenha123");

        Cartao cartaoCredito = new Cartao("Nubank", "12/2030", 2500, FormaPagamento.CREDITO, Bandeira.VISA);
        Cartao cartaoDebito = new Cartao("Santander", "12/2033", 1500, FormaPagamento.CREDITO_E_DEBITO, Bandeira.VISA);

        Meta meta1 = new Meta("Viagem para acapulco", 12000);
        Meta meta2 = new Meta("Guitarra nova", 3000);

        Despesa depesaSemCartao = new Despesa(250, "05/11/2023", TipoDespesa.AGUA);
        Despesa depesaComCartao = new Despesa(600, "07/11/2023", TipoDespesa.FATURA_CARTAO, cartaoCredito);

        Receita receitaSemCartao = new Receita(700, "20/10/2023", TipoRecebimento.FREELANCE);
        Receita receitaComCartao = new Receita(3500, "05/10/2023", TipoRecebimento.SALARIO, cartaoDebito);

        System.out.println("Bem vindo: " + usuario.getNome());

        List<Meta> metas = new LinkedList<>();
        metas.add(meta1);
        metas.add(meta2);

        System.out.println("\nSuas metas são:");
        for (int i = 0; i < metas.size(); i++) {
            System.out.println(metas.get(i).getDescricao() + " R$ " + metas.get(i).getValor());
        }

        List<Despesa> despesas = new LinkedList<>();
        despesas.add(depesaSemCartao);
        despesas.add(depesaComCartao);

        System.out.println("\nSuas despesas são:");
        for (int i = 0; i < despesas.size(); i++) {
            System.out.println(despesas.get(i).consultarDespesa());
        }

        List<Receita> receitas = new LinkedList<>();
        receitas.add(receitaSemCartao);
        receitas.add(receitaComCartao);

        System.out.println("\nSuas receitas são:");
        for (int i = 0; i < receitas.size(); i++) {
            System.out.println(receitas.get(i).consultarReceita());
        }

    }
}
