package org.YagoSantos.projeto.dao.Impl;

import org.YagoSantos.projeto.dao.AcomodacoesDao;
import org.YagoSantos.projeto.dao.ConsumoDao;
import org.YagoSantos.projeto.dao.FaturaDao;
import org.YagoSantos.projeto.dao.HospedagemDao;
import org.YagoSantos.projeto.exception.EntidadeNãoEncontradaException;
import org.YagoSantos.projeto.model.Consumo;
import org.YagoSantos.projeto.model.Fatura;
import org.YagoSantos.projeto.model.Hospedagem;
import org.YagoSantos.projeto.util.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class FaturaDaoImpl extends DaoGenericoImpl<Fatura, Integer> implements FaturaDao {

    private static HospedagemDao hospedagemDao = new HospedagemDaoImpl();
    private static ConsumoDao consumoDao = new ConsumoDaoImpl();

    protected String getNomeTabela() {
        return "fatura";
    };

    protected String getNomeColunaId() {
        return "id";
    };

    protected String getSqlInsert() {
        return "INSERT INTO fatura (hospedagem_id, dataEmissao, numDiarias, valorDiarias, valorConsumido, valorTotal) VALUES (?, ?, ?, ?, ?, ?)";
    };

    protected String getSqlUpdate() {
        return "UPDATE fatura SET hospedagem_id = ?, dataEmissao = ?, numDiarias = ?, valorDiarias = ?, valorConsumido = ?, valorTotal = ? WHERE id = ?";
    };

    protected void preencherStatementInsert(PreparedStatement stmt, Fatura entidade) throws SQLException {
        stmt.setInt(1, entidade.getHospedagem().getId());
        stmt.setString(2, entidade.getDataEmissão().toString());
        stmt.setInt(3, entidade.getNumDiarias());
        stmt.setDouble(4, entidade.getValorDiaria());
        stmt.setDouble(5, entidade.getValorConsumido());
        stmt.setDouble(6, entidade.getValorTotal());
    };

    protected void preencherStatementUpdate(PreparedStatement stmt, Fatura entidade) throws SQLException {
        stmt.setInt(1, entidade.getHospedagem().getId());
        stmt.setString(2, entidade.getDataEmissão().toString());
        stmt.setInt(3, entidade.getNumDiarias());
        stmt.setDouble(4, entidade.getValorDiaria());
        stmt.setDouble(5, entidade.getValorConsumido());
        stmt.setDouble(6, entidade.getValorTotal());
        stmt.setInt(7, entidade.getId());
    };

    protected Fatura mapearResultSet(ResultSet rs) throws SQLException {
        Hospedagem hospedagem = hospedagemDao.buscarPorId(rs.getInt("hospedagem_id"));
        List<Consumo> consumos = consumoDao.listarPorHospedagem(hospedagem.getId());

        Fatura fatura = new Fatura();
        fatura.setHospedagem(hospedagem);
        fatura.setItensConsumidos(consumos);;
        fatura.setDataEmissão(rs.getObject("dataEmissao", LocalDateTime.class));
        fatura.setNumDiarias(rs.getInt("numDiarias"));
        fatura.setValorDiaria(rs.getDouble("valorDiarias"));
        fatura.setValorConsumido(rs.getDouble("valorConsumido"));
        fatura.setValorTotal(rs.getDouble("valorTotal"));

        return fatura;
    };

    public Fatura buscarPorHospedagem(int hospedagemId) {
        String sql = "SELECT * FROM fatura WHERE hospedagem_id = ?";

        try(Connection conn = ConexaoFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, hospedagemId);
            try(ResultSet rs = stmt.executeQuery()) {
                if(rs.next()) {
                    return mapearResultSet(rs);
                }
            }
        } catch (SQLException e) {
            throw new EntidadeNãoEncontradaException("Não foi possível encontra a entidade Fatura no Banco de dados" + e.getMessage());
        }
        return null;
    }
}
