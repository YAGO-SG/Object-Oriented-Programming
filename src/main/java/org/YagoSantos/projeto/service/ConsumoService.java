package org.YagoSantos.projeto.service;

import org.YagoSantos.projeto.dao.ConsumoDao;
import org.YagoSantos.projeto.dao.Impl.ConsumoDaoImpl;
import org.YagoSantos.projeto.model.Consumo;

public class ConsumoService {

    private static ConsumoDao consumoDao = new ConsumoDaoImpl();

    public void cadastrar(Consumo consumo) {
        consumoDao.salvar(consumo);
    }


}
