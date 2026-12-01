package org.YagoSantos.projeto.dao.Impl;

import org.YagoSantos.projeto.dao.ProdutoDao;
import org.YagoSantos.projeto.model.Produto;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProdutoDaoImpl extends DaoGenericoImpl<Produto, Integer> implements ProdutoDao {

    protected String getNomeTabela() {
        return "produtos";
    }

    protected String getNomeColunaId() {
        return "id";
    }

    protected String getSqlInsert() {
        return "INSERT INTO produtos (nome, preco) VALUES (?, ?)";
    }

    protected String getSqlUpdate() {
        return "UPDATE produtos SET nome = ?, preco = ? WHERE id = ?";
    }

    protected void preencherStatementInsert(PreparedStatement stmt, Produto entidade) throws SQLException {
        stmt.setString(1, entidade.getNome());
        stmt.setDouble(2, entidade.getPreco());
    }

    protected void preencherStatementUpdate(PreparedStatement stmt, Produto entidade) throws SQLException {
        stmt.setString(1, entidade.getNome());
        stmt.setDouble(2, entidade.getPreco());
        stmt.setInt(3, entidade.getId());
    }

    protected Produto mapearResultSet(ResultSet rs) throws SQLException {
        return new Produto(rs.getInt("id"), rs.getString("nome"), rs.getDouble("preco"));
    }
}
