package br.com.fintech.dominio.dao;

import br.com.fintech.dominio.controller.Receita;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecebimentoDAO {
    String jdbcURL = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL";
    String dbUser = "seuUsuario";
    String dbPassword = "suaSenha";

    private static final String INSERT_SQL = "INSERT INTO RECEBIMENTO (cd_recebimento, cd_usuario, id_tp_receb, dt_data_recebimento, vl_valor_recebimento) VALUES (?, ?, ?, SYSDATE, ?)";

    public void inserirRecebimento(int codigoRecebimento, int codigoUsuario, int codigoTipoRecebimento, double valorRecebimento) {
        try (Connection connection = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_SQL)) {

            preparedStatement.setInt(1, codigoRecebimento);
            preparedStatement.setInt(2, codigoUsuario);
            preparedStatement.setInt(3, codigoTipoRecebimento);
            preparedStatement.setDouble(4, valorRecebimento);

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Inserção de Recebimento bem-sucedida.");
            } else {
                System.out.println("A inserção de Recebimento não teve êxito.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static final String SELECT_ALL_RECEBIMENTOS_SQL = "SELECT * FROM RECEBIMENTO";

    public List<Receita> consultarRecebimentos() {
        List<Receita> receitas = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_RECEBIMENTOS_SQL);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                int codigoRecebimento = resultSet.getInt("cd_recebimento");
                int codigoUsuario = resultSet.getInt("cd_usuario");
                int codigoTipoRecebimento = resultSet.getInt("id_tp_receb");
                double valorRecebimento = resultSet.getDouble("vl_valor_recebimento");

                Receita receita = new Receita(codigoRecebimento, codigoUsuario, codigoTipoRecebimento, valorRecebimento);
                receitas.add(receita);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return receitas;
    }
}
