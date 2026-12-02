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
            Connection conn = DriverManager.getConnection(URL);
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("PRAGMA foreign_keys = ON;");
            }
            return conn;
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
                "cpf TEXT NOT NULL UNIQUE" +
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

        String sqlHospedagens = "CREATE TABLE IF NOT EXISTS hospedagens (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "cliente_cpf TEXT NOT NULL," +
                "acomodacao_numero INTEGER NOT NULL," +
                "entrada_prevista TEXT NOT NULL," +
                "saida_prevista TEXT NOT NULL," +
                "entrada_real TEXT," +
                "saida_real TEXT," +
                "status VARCHAR(20) NOT NULL," +
                "valor_total REAL DEFAULT 0.0," +
                "FOREIGN KEY (cliente_cpf) REFERENCES clientes(cpf)," +
                "FOREIGN KEY (acomodacao_numero) REFERENCES acomodacoes(numero)" +
                ");";

        String sqlConsumo = "CREATE TABLE IF NOT EXISTS consumo ( " +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "produto_id INTEGER NOT NULL, " +
                "hospedagem_id INTEGER NOT NULL, " +
                "quantidade INTEGER NOT NULL, " +
                "dataHora TEXT NOT NULL, " +
                "precoUni REAL NOT NULL, " +
                "FOREIGN KEY (produto_id) REFERENCES produtos(id), " +
                "FOREIGN KEY (hospedagem_id) REFERENCES hospedagens(id) " +
                ");";

        String sqlFatura = "CREATE TABLE IF NOT EXISTS fatura (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "hospedagem_id INTEGER NOT NULL, " +
                "dataEmissao TXT NOT NULL, " +
                "numDiarias INTEGER NOT NULL, " +
                "valorDiarias REAL NOT NULL, " +
                "valorConsumido REAL NOT NULL, " +
                "valorTotal REAL NOT NULL, " +
                "FOREIGN KEY (hospedagem_id) REFERENCES hospedagens(id)" +
                ");";   

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlClientes);
            stmt.execute(sqlAcomodacoes);
            stmt.execute(sqlProdutos);
            stmt.execute(sqlHospedagens);
            stmt.execute(sqlConsumo);
            stmt.execute(sqlFatura);
        } catch (SQLException e) {
            throw new ErroConexãoBancoDeDados("Erro ao criar tabelas no banco de dados: " + e.getMessage());
        }
    }
}
