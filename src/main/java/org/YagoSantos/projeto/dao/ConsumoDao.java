package org.YagoSantos.projeto.dao;

import org.YagoSantos.projeto.model.Consumo;

import java.util.List;

public interface ConsumoDao extends DaoGenerico<Consumo, Integer> {
    List<Consumo> listarPorHospedagem(int hospedagemId);
}
