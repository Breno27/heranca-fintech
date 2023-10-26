package br.com.fintech.testes;

import br.com.fintech.dominio.controller.Receita;
import br.com.fintech.dominio.dao.RecebimentoDAO;

import java.sql.SQLException;
import java.util.List;

public class RecebimentoDAOTest {
    public static void main(String[] args) throws SQLException {

        RecebimentoDAO recebimentoDAO = new RecebimentoDAO();

        recebimentoDAO.inserirRecebimento(1, 2, 3, 122.4);
        recebimentoDAO.inserirRecebimento(2, 2, 2, 530.7);
        recebimentoDAO.inserirRecebimento(3, 2, 2, 320.5);
        recebimentoDAO.inserirRecebimento(4, 2, 3, 210.2);
        recebimentoDAO.inserirRecebimento(5, 2, 3, 10.2);

        List<Receita> resultado = recebimentoDAO.consultarRecebimentos();

        resultado.forEach(System.out::println);
    }
}

