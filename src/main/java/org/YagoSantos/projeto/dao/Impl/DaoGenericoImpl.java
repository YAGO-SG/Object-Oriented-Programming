package org.YagoSantos.projeto.dao.Impl;

import org.YagoSantos.projeto.dao.DaoGenerico;
import org.YagoSantos.projeto.exception.*;
import org.YagoSantos.projeto.util.ConexaoFactory;

import javax.xml.transform.Result;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

abstract class DaoGenericoImpl<T, ID> implements DaoGenerico<T, ID> {

    protected abstract String getNomeTabela();

    protected abstract String getNomeColunaId();

    protected abstract String getSqlInsert();

    protected abstract String getSqlUpdate();

    protected abstract void preencherStatementInsert(PreparedStatement stmt, T entidade) throws SQLException;

    protected abstract void preencherStatementUpdate(PreparedStatement stmt, T entidade) throws SQLException;

    protected abstract T mapearResultSet(ResultSet rs) throws SQLException;

    @Override
    public void salvar(T entidade) {
       String sql = getSqlInsert();
       try(Connection conn = ConexaoFactory.getConnection();
       PreparedStatement stmt = conn.prepareStatement(sql)) {
            preencherStatementInsert(stmt, entidade);
            stmt.executeUpdate();
       } catch(SQLException e) {
           throw new ErroSalvarEntidadeBancoDeDados("não foi possível salvar o objeto no banco de dados" + e.getMessage());
       }
    }

    @Override
    public T buscarPorId(ID id) {
        String sql = "SELECT * FROM " + getNomeTabela() + " WHERE " + getNomeColunaId() + " = ?";
        try(Connection conn = ConexaoFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);

            try(ResultSet res = stmt.executeQuery()) {
                if(res.next()) {
                    return mapearResultSet(res);
                }
            }
        } catch (SQLException e) {
            throw new EntidadeNãoEncontradaException("não foi possível encontrar a entidade." + e.getMessage());
        }
        return null;
    }

    @Override
    public void deletar(ID id) {
       String sql = "DELETE FROM " + getNomeTabela() + " WHERE " + getNomeColunaId() + " = ?";
       try(Connection conn = ConexaoFactory.getConnection();
       PreparedStatement stmt = conn.prepareStatement(sql)) {
           stmt.setObject(1, id);
           stmt.executeUpdate();

       } catch (SQLException e) {
           throw new EntidadeNãoDeletadaException("não foi possível deletar esta entidade." + e.getMessage());
       }
    }

    @Override
    public List<T> listarTodos() {
       String sql = "SELECT * FROM " + getNomeTabela();
       List<T> lista = new ArrayList<>();
       try(Connection conn = ConexaoFactory.getConnection();
           PreparedStatement stmt = conn.prepareStatement(sql);
           ResultSet res = stmt.executeQuery()) {
           while(res.next()) {
               lista.add(mapearResultSet(res));
           }
       } catch (SQLException e) {
           throw new ListaNãoColetadaException("não foi possível listas os objetos de " + getNomeTabela() + "! " + e.getMessage());
       }
        return lista;
    }

    @Override
    public void atualizar(T entidade) {
        String sql = getSqlUpdate();
        try(Connection conn = ConexaoFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            preencherStatementUpdate(stmt, entidade);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new EntidadeNãoAtualizadaException("não foi possível atualizar esta entidade" + e.getMessage());
        }
    }
}
