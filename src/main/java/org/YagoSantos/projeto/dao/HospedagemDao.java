package org.YagoSantos.projeto.dao;

import org.YagoSantos.projeto.enums.StatusHospedagem;
import org.YagoSantos.projeto.model.Hospedagem;

import java.util.List;

public interface HospedagemDao extends DaoGenerico<Hospedagem, Integer> {

    Hospedagem buscarHospedagem(String clienteCPF, StatusHospedagem status);

    List<Hospedagem> buscarHistóricoHospedagens(String clienteCPF);
}
