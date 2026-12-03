package org.YagoSantos.projeto.dao;

import org.YagoSantos.projeto.model.Fatura;

public interface FaturaDao extends DaoGenerico<Fatura, Integer> {
    Fatura buscarPorHospedagem(int HospedagemId);
}
