package br.com.fintech.dominio.dao;

import br.com.fintech.dominio.controller.Despesa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DespesaDAO {
    private String jdbcURL = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL";
    private String dbUser = "seuUsuario";
    private String dbPassword = "suaSenha";

    private static final String INSERT_DESPESA_SQL = "INSERT INTO DESPESA (cd_despesa, cd_usuario, id_tp_despesa, dt_data_despesa, vl_valor_despesa) VALUES (?, ?, ?, SYSDATE, ?)";

    public void inserirDespesa(int codigoDespesa, int codigoUsuario, int codigoTipoDespesa, double valorDespesa) {
        try (Connection connection = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_DESPESA_SQL)) {

            preparedStatement.setInt(1, codigoDespesa);
            preparedStatement.setInt(2, codigoUsuario);
            preparedStatement.setInt(3, codigoTipoDespesa);
            preparedStatement.setDouble(4, valorDespesa);

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Inserção de Despesa bem-sucedida.");
            } else {
                System.out.println("A inserção de Despesa não teve êxito.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static final String SELECT_ALL_DESPESAS_SQL = "SELECT * FROM RECEBIMENTO";

    public List<Despesa> consultarDespesas() {
        List<Despesa> despesas = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_DESPESAS_SQL);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                int codigoDespesa = resultSet.getInt("cd_despesa");
                int codigoUsuario = resultSet.getInt("cd_usuario");
                int codigoTipoDespesa = resultSet.getInt("id_tp_despesa");
                double valorDespesa = resultSet.getDouble("vl_valor_despesa");

                Despesa despesa = new Despesa(codigoDespesa, codigoUsuario, codigoTipoDespesa, valorDespesa);
                despesas.add(despesa);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return despesas;
    }
}
