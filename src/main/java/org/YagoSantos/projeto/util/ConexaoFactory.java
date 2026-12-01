package org.YagoSantos.projeto.util;

import org.YagoSantos.projeto.exception.ErroConexãoBancoDeDados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoFactory {

    private static final String URL = "jdbc:sqlite:database.db";

    private ConexaoFactory() {}

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            throw new ErroConexãoBancoDeDados("Erro ao conectar ao banco de dados: " + e.getMessage());
        }
    }

    public static void criarTabelas() {
        String sqlClientes = "CREATE TABLE IF NOT EXISTS clientes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nome TEXT NOT NULL," +
                "endereco TEXT NOT NULL," +
                "telefone TEXT NOT NULL," +
                "email TEXT NOT NULL," +
                "cpf TEXT NOT NULL" +
                ");";

        String sqlAcomodacoes = "CREATE TABLE IF NOT EXISTS acomodacoes (" +
                "numero INTEGER PRIMARY KEY," +
                "preco REAL NOT NULL," +
                "capacidade INTEGER NOT NULL," +
                "status VARCHAR(20) NOT NULL," +
                "tipo VARCHAR(20) NOT NULL" +
                ");";

        String sqlProdutos = "CREATE TABLE IF NOT EXISTS produtos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nome TEXT NOT NULL," +
                "preco REAL NOT NULL" +
                ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlClientes);
            stmt.execute(sqlAcomodacoes);
            stmt.execute(sqlProdutos);
        } catch (SQLException e) {
            throw new ErroConexãoBancoDeDados("Erro ao criar tabelas no banco de dados: " + e.getMessage());
        }
    }
}
