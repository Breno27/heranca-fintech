package br.com.fintech.dominio.dao;

import br.com.fintech.dominio.controller.Investimento;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InvestimentoDAO {
    private String jdbcURL = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL";
    private String dbUser = "seuUsuario";
    private String dbPassword = "suaSenha";

    private static final String INSERT_INVESTIMENTO_SQL = "INSERT INTO INVESTIMENTO (cd_investimento, cd_usuario, ds_investimento, vl_investido, dt_investimento, rendimento) VALUES (?, ?, ?, ?, SYSDATE, ?)";

    public void inserirInvestimento(int codigoInvestimento, int codigoUsuario, String descricaoInvestimento, double valorInvestido, double rendimento) {
        try (Connection connection = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INVESTIMENTO_SQL)) {

            preparedStatement.setInt(1, codigoInvestimento);
            preparedStatement.setInt(2, codigoUsuario);
            preparedStatement.setString(3, descricaoInvestimento);
            preparedStatement.setDouble(4, valorInvestido);
            preparedStatement.setDouble(5, rendimento);

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Inserção de Investimento bem-sucedida.");
            } else {
                System.out.println("A inserção de Investimento não teve êxito.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static final String SELECT_ALL_INVESTIMENTOS_SQL = "SELECT * FROM INVESTIMENTO";

    public List<Investimento> consultarInvestimentos() {
        List<Investimento> investimentos = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_INVESTIMENTOS_SQL);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                int codigoInvestimento = resultSet.getInt("cd_investimento");
                int codigoUsuario = resultSet.getInt("cd_usuario");
                String descricaoInvestimento = resultSet.getString("ds_investimento");
                double valorInvestido = resultSet.getDouble("vl_investido");
                double rendimento = resultSet.getDouble("rendimento");

                Investimento investimento = new Investimento(codigoInvestimento, codigoUsuario, descricaoInvestimento, valorInvestido, rendimento);
                investimentos.add(investimento);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return investimentos;
    }
}
