package org.YagoSantos.projeto.util;

import org.YagoSantos.projeto.exception.ErroConexãoBancoDeDados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoFactory {

    private static final String URL = "jdbc:sqlite:../../../../DataBase/bank.db";

    private ConexaoFactory() {}

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            throw new ErroConexãoBancoDeDados("Erro ao conectar ao banco de dados: " + e.getMessage());
        }
    }

    public static void criarTabelas() {
        String sql = "CREATE TABLE IF NOT EXISTS clientes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nome TEXT NOT NULL," +
                "endereco TEXT NOT NULL," +
                "telefone TEXT NOT NULL," +
                "email TEXT NOT NULL," +
                "cpf TEXT NOT NULL" +
                ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            throw new ErroConexãoBancoDeDados("Erro ao criar tabelas no banco de dados: " + e.getMessage());
        }
    }
}
