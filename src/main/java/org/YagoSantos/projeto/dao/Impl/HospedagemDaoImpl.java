package org.YagoSantos.projeto.dao.Impl;

import org.YagoSantos.projeto.dao.AcomodacoesDao;
import org.YagoSantos.projeto.dao.ClienteDao;
import org.YagoSantos.projeto.dao.HospedagemDao;
import org.YagoSantos.projeto.enums.StatusAcomodações;
import org.YagoSantos.projeto.enums.StatusHospedagem;
import org.YagoSantos.projeto.exception.ErroConexãoBancoDeDados;
import org.YagoSantos.projeto.model.Acomodacoes;
import org.YagoSantos.projeto.model.Cliente;
import org.YagoSantos.projeto.model.Hospedagem;
import org.YagoSantos.projeto.util.ConexaoFactory;
import org.YagoSantos.projeto.util.FabricaDeDaos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class HospedagemDaoImpl extends DaoGenericoImpl<Hospedagem, Integer> implements HospedagemDao {

    private ClienteDao clienteDao = new ClienteDaoImpl();
    private AcomodacoesDao acomodacoesDao = new AcomodacoesDaoImpl();

    protected String getNomeTabela() {
        return "hospedagens";
    }

    protected String getNomeColunaId() {
        return "id";
    }

    protected String getSqlInsert() {
        return "INSERT INTO hospedagens (cliente_cpf, acomodacao_numero, entrada_prevista, saida_prevista, entrada_real, saida_real, status, valor_total) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    }

    protected String getSqlUpdate() {
        return "UPDATE hospedagens SET cliente_cpf = ?, acomodacao_numero = ?, entrada_prevista = ?, saida_prevista = ?, entrada_real = ?, saida_real = ?, status = ?, valor_total = ? WHERE id = ?";
    }

    protected void preencherStatementInsert(PreparedStatement stmt, Hospedagem entidade) throws SQLException {
        stmt.setString(1, entidade.getCliente().getCPF());
        stmt.setInt(2, entidade.getAcomodacao().getNumeroQuarto()   );
        stmt.setString(3, entidade.getEntradaPrevista().toString());
        stmt.setString(4, entidade.getSaidaPrevista().toString());
        stmt.setString(5, entidade.getEntradaReal() != null ? entidade.getEntradaReal().toString() : null);
        stmt.setString(6, entidade.getSaidaReal() != null ? entidade.getSaidaReal().toString() : null);
        stmt.setString(7, entidade.getStatus().name());
        stmt.setDouble(8, entidade.getValorTotal());
    }

    protected void preencherStatementUpdate(PreparedStatement stmt, Hospedagem entidade) throws SQLException {
        stmt.setString(1, entidade.getCliente().getCPF());
        stmt.setInt(2, entidade.getAcomodacao().getNumeroQuarto());
        stmt.setString(3, entidade.getEntradaPrevista().toString());
        stmt.setString(4, entidade.getSaidaPrevista().toString());
        stmt.setString(5, entidade.getEntradaReal() != null ? entidade.getEntradaReal().toString() : null);
        stmt.setString(6, entidade.getSaidaReal() != null ? entidade.getSaidaReal().toString() : null);
        stmt.setString(7, entidade.getStatus().name());
        stmt.setDouble(8, entidade.getValorTotal());
        stmt.setInt(9, entidade.getId());
    }

    protected Hospedagem mapearResultSet(ResultSet rs) throws SQLException {
        Cliente cliente = clienteDao.buscarPorId(rs.getString("cliente_cpf"));
        Acomodacoes acomodacao = acomodacoesDao.buscarPorId(rs.getInt("acomodacao_numero"));

        Hospedagem hospedagem = new Hospedagem();

        hospedagem.setId(rs.getInt("id"));
        hospedagem.setCliente(cliente);
        hospedagem.setAcomodacao(acomodacao);
        hospedagem.setEntradaPrevista(rs.getObject("entrada_prevista", LocalDateTime.class));
        hospedagem.setSaidaPrevista(rs.getObject("saida_prevista", LocalDateTime.class));
        hospedagem.setEntradaReal(rs.getObject("entrada_real", LocalDateTime.class));
        hospedagem.setSaidaReal(rs.getObject("saida_real", LocalDateTime.class));
        hospedagem.setStatus(StatusHospedagem.valueOf(rs.getString("status")));
        hospedagem.setValorTotal(rs.getDouble("valor_total"));

        return hospedagem;
    }

    public Hospedagem buscarHospedagem(String clienteCPF, StatusHospedagem status2) {
        String sql = "SELECT * FROM hospedagens WHERE cliente_cpf = ? AND status = ? ";
        try (Connection conn = ConexaoFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, clienteCPF);
            stmt.setString(2, status2.name());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearResultSet(rs);
                }
            }
        } catch (SQLException e) {
            throw new ErroConexãoBancoDeDados("Erro ao buscar hospedagem: " + e.getMessage());
        }
        return null;
    }

    public List<Hospedagem> buscarHistóricoHospedagens(String clienteCPF) {
        String sql = "SELECT * FROM hospedagens WHERE cliente_cpf = ?";
        try (Connection conn = ConexaoFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, clienteCPF);
            try (ResultSet rs = stmt.executeQuery()) {
                List<Hospedagem> historico = new ArrayList<>();
                while (rs.next()) {
                    historico.add(mapearResultSet(rs));
                }
                return historico;
            }
        } catch (SQLException e) {
            throw new ErroConexãoBancoDeDados("Erro ao buscar histórico de hospedagens: " + e.getMessage());
        }
    }
}
