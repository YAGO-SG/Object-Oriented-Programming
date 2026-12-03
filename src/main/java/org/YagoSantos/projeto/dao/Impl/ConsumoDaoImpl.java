package org.YagoSantos.projeto.dao.Impl;

import org.YagoSantos.projeto.dao.ConsumoDao;
import org.YagoSantos.projeto.dao.HospedagemDao;
import org.YagoSantos.projeto.dao.ProdutoDao;
import org.YagoSantos.projeto.exception.ListaNãoColetadaException;
import org.YagoSantos.projeto.model.Acomodacoes;
import org.YagoSantos.projeto.model.Consumo;
import org.YagoSantos.projeto.model.Hospedagem;
import org.YagoSantos.projeto.model.Produto;
import org.YagoSantos.projeto.util.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ConsumoDaoImpl extends DaoGenericoImpl<Consumo, Integer> implements ConsumoDao {

    private static ProdutoDao produtoDao = new ProdutoDaoImpl();
    private static HospedagemDao hospedagemDao = new HospedagemDaoImpl();

    protected String getNomeTabela() {
        return "consumo";
    };

    protected String getNomeColunaId() {
        return "id";
    };

    protected String getSqlInsert() {
        return "INSERT INTO consumo (produto_id, hospedagem_id, quantidade, dataHora, precoUni) VALUES (?, ?, ?, ?, ?)";
    };

    protected String getSqlUpdate() {
        return "UPDATE consumo SET produto_id = ?, hospedagem_id = ?, quantidade = ?, dataHora = ?, precoUni = ? WHERE id = ?";
    };

    protected void preencherStatementInsert(PreparedStatement stmt, Consumo entidade) throws SQLException {
        stmt.setInt(1, entidade.getProduto().getId());
        stmt.setInt(2, entidade.getHospedagem().getId());
        stmt.setInt(3, entidade.getQuantidade());
        stmt.setString(4, entidade.getDataHora().toString());
        stmt.setDouble(5, entidade.getPrecoUnitario());
    };

    protected void preencherStatementUpdate(PreparedStatement stmt, Consumo entidade) throws SQLException {
        stmt.setInt(1, entidade.getProduto().getId());
        stmt.setInt(2, entidade.getHospedagem().getId());
        stmt.setInt(3, entidade.getQuantidade());
        stmt.setString(4, entidade.getDataHora().toString());
        stmt.setDouble(5, entidade.getPrecoUnitario());
        stmt.setInt(6, entidade.getId());
    };

    protected Consumo mapearResultSet(ResultSet rs) throws SQLException {
        Produto produto = produtoDao.buscarPorId(rs.getInt("produto_id"));
        Hospedagem hospedagem = hospedagemDao.buscarPorId(rs.getInt("hospedagem_id"));

        Consumo consumo = new Consumo();
        consumo.setProduto(produto);
        consumo.setHospedagem(hospedagem);
        consumo.setQuantidade(rs.getInt("quantidade"));
        consumo.setDataHora(rs.getObject("dataHora", LocalDateTime.class));
        consumo.setPrecoUnitario(rs.getDouble("precoUni"));

        return consumo;
    };

    public List<Consumo> listarPorHospedagem(int hospedagemId) {
        String sql = "SELECT * FROM consumo WHERE hospedagem_id = ?";
        List<Consumo> lista = new ArrayList<>();

        try(Connection conn = ConexaoFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, hospedagemId);
            try(ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearResultSet(rs));
                }
            };
            return lista;
        } catch (SQLException e) {
            throw new ListaNãoColetadaException("Não foi possível coletar lista de consumos por hospedagem: " + e.getMessage());
        }
    }
}
