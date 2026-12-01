package org.YagoSantos.projeto.dao.Impl;

import org.YagoSantos.projeto.dao.AcomodacoesDao;
import org.YagoSantos.projeto.enums.StatusAcomodações;
import org.YagoSantos.projeto.enums.TiposAcomodações;
import org.YagoSantos.projeto.exception.ListaNãoColetadaException;
import org.YagoSantos.projeto.model.Acomodacoes;
import org.YagoSantos.projeto.util.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AcomodacoesDaoImpl extends DaoGenericoImpl<Acomodacoes, Integer> implements AcomodacoesDao {

    protected String getNomeTabela() {
        return "acomodacoes";
    }

    protected String getNomeColunaId() {;
        return "numero";
    }

    protected String getSqlInsert() {;
        return "INSERT INTO acomodacoes (numero, preco, capacidade, status, tipo) VALUES (?, ?, ?, ?, ?)";
    }

    protected String getSqlUpdate() {
        return "UPDATE acomodacoes SET preco = ?, capacidade = ?, status = ?, tipo = ? WHERE numero = ?";
    }

    protected void preencherStatementInsert(PreparedStatement stmt, Acomodacoes entidade) throws SQLException {
        stmt.setInt(1, entidade.getNumeroQuarto());
        stmt.setDouble(2, entidade.getPrecoDiaria());
        stmt.setInt(3, entidade.getCapacidade());
        stmt.setString(4, entidade.getStatus().name());
        stmt.setString(5, entidade.getTipo().name());
    }

    protected void preencherStatementUpdate(PreparedStatement stmt, Acomodacoes entidade) throws SQLException {
        stmt.setDouble(1, entidade.getPrecoDiaria());
        stmt.setInt(2, entidade.getCapacidade());
        stmt.setString(3, entidade.getStatus().name());
        stmt.setString(4, entidade.getTipo().name());
        stmt.setInt(5, entidade.getNumeroQuarto());
    }

    protected Acomodacoes mapearResultSet(ResultSet rs) throws SQLException {
        return new Acomodacoes(
                rs.getInt("numero"),
                rs.getDouble("preco"),
                rs.getInt("capacidade"),
                StatusAcomodações.valueOf(rs.getString("status")),
                TiposAcomodações.valueOf(rs.getString("tipo"))
        );
    }

    public List<Acomodacoes> listarStatus(String status) {
        String sql = "SELECT * FROM acomodacoes WHERE status = ?";
        List<Acomodacoes> lista = new ArrayList<>();

        try (Connection conn = ConexaoFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);

            try (ResultSet res = stmt.executeQuery()) {
                while (res.next()) {
                    lista.add(mapearResultSet(res));
                }
            }
        } catch (SQLException e) {
            throw new ListaNãoColetadaException("Não foi possível recuperar a lista de acomodações disponíveis: " + e.getMessage());
        }

        return lista;
    }
}
