package org.YagoSantos.projeto.dao;

import org.YagoSantos.projeto.model.Acomodacoes;

import java.util.List;

public interface AcomodacoesDao extends DaoGenerico<Acomodacoes, Integer> {

    List<Acomodacoes> listarStatus(String status);
}
