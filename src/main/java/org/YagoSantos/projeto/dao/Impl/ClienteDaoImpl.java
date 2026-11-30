package org.YagoSantos.projeto.dao.Impl;

import org.YagoSantos.projeto.dao.ClienteDao;
import org.YagoSantos.projeto.model.Cliente;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDaoImpl extends DaoGenericoImpl<Cliente, String> implements ClienteDao {

    protected String getNomeTabela() {
        return "clientes";
    }

    protected String getNomeColunaId() {return "cpf"; }

    protected String getSqlInsert() {
        return "INSERT INTO clientes (nome, endereco, telefone, email, cpf) VALUES (?, ?, ?, ?, ?)";
    }

    protected String getSqlUpdate() {
        return "UPDATE clientes SET nome = ?, endereco = ?, telefone = ?, email = ? WHERE cpf = ?";
    }

    protected void preencherStatementInsert(PreparedStatement stmt, Cliente cliente) throws SQLException {
        stmt.setString(1, cliente.getNome());
        stmt.setString(2, cliente.getEndereco());
        stmt.setString(3, cliente.getTelefone());
        stmt.setString(4, cliente.getEmail());
        stmt.setString(5, cliente.getCPF());
    }

    protected void preencherStatementUpdate(PreparedStatement stmt, Cliente cliente) throws SQLException {
        stmt.setString(1, cliente.getNome());
        stmt.setString(2, cliente.getEndereco());
        stmt.setString(3, cliente.getTelefone());
        stmt.setString(4, cliente.getEmail());
        stmt.setString(5, cliente.getCPF());
    }

    protected Cliente mapearResultSet(ResultSet res) throws SQLException {
        return new Cliente(res.getString("nome"),
                res.getString("endereco"),
                res.getString("telefone"),
                res.getString("email"),
                res.getString("cpf"));
    }
}
