package br.com.fintech.testes;

import br.com.fintech.dominio.controller.Investimento;
import br.com.fintech.dominio.dao.InvestimentoDAO;

import java.sql.SQLException;
import java.util.List;

public class InvestimentoDAOTest {
    public static void main(String[] args) throws SQLException {

        InvestimentoDAO investimentoDAO = new InvestimentoDAO();

        investimentoDAO.inserirInvestimento(1, 2, "Investimento 1", 1000.0, 50.0);
        investimentoDAO.inserirInvestimento(2, 2, "Investimento 2", 1500.0, 75.0);
        investimentoDAO.inserirInvestimento(3, 2, "Investimento 3", 800.0, 40.0);
        investimentoDAO.inserirInvestimento(4, 2, "Investimento 4", 1200.0, 60.0);
        investimentoDAO.inserirInvestimento(5, 2, "Investimento 5", 2000.0, 100.0);

        List<Investimento> resultado = investimentoDAO.consultarInvestimentos();

        resultado.forEach(System.out::println);
    }
}
