package org.YagoSantos.projeto.service;

import org.YagoSantos.projeto.dao.ConsumoDao;
import org.YagoSantos.projeto.dao.Impl.ConsumoDaoImpl;
import org.YagoSantos.projeto.model.Consumo;

import java.util.List;

public class ConsumoService {

    private static ConsumoDao consumoDao = new ConsumoDaoImpl();

    public void cadastrar(Consumo consumo) {
        consumoDao.salvar(consumo);
    }

    public List<Consumo> listarPorHospedagem(int hospedagemId) {
        return consumoDao.listarPorHospedagem(hospedagemId);
    }

    public void atualizar(Consumo consumo) {
        consumoDao.atualizar(consumo);
    }

}
