package br.com.fintech.testes;

import br.com.fintech.dominio.controller.Despesa;
import br.com.fintech.dominio.dao.DespesaDAO;

import java.util.List;

public class DespesaDAOTest {
    public static void main(String[] args) {
        DespesaDAO despesaDAO = new DespesaDAO();

        despesaDAO.inserirDespesa(1, 2, 3, 123.3);
        despesaDAO.inserirDespesa(2, 2, 2, 121.6);
        despesaDAO.inserirDespesa(3, 2, 2, 120.2);
        despesaDAO.inserirDespesa(4, 2, 3, 202.2);
        despesaDAO.inserirDespesa(5, 2, 3, 1034.2);

        List<Despesa> resultado = despesaDAO.consultarDespesas();

        resultado.forEach(System.out::println);
    }

}
