package org.YagoSantos.projeto.service;

import org.YagoSantos.projeto.dao.FaturaDao;
import org.YagoSantos.projeto.dao.HospedagemDao;
import org.YagoSantos.projeto.dao.Impl.FaturaDaoImpl;
import org.YagoSantos.projeto.dao.Impl.HospedagemDaoImpl;
import org.YagoSantos.projeto.enums.StatusAcomodações;
import org.YagoSantos.projeto.enums.StatusHospedagem;
import org.YagoSantos.projeto.exception.EntidadeNãoEncontradaException;
import org.YagoSantos.projeto.model.Consumo;
import org.YagoSantos.projeto.model.Fatura;
import org.YagoSantos.projeto.model.Hospedagem;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class FaturaService {

    private FaturaDao faturaDao = new FaturaDaoImpl();
    private HospedagemService hospedagemService = new HospedagemService();
    private ConsumoService consumoService = new ConsumoService();
    private AcomodacoesService acomodacoesService = new AcomodacoesService();

    public void cadastrar(Fatura fatura) {
        faturaDao.salvar(fatura);
    }

    public Fatura realizarCheckOut(String clienteCPF) {
        Hospedagem hospedagem = hospedagemService.buscarHospedagem(clienteCPF, StatusHospedagem.EM_ANDAMENTO);
        if (hospedagem == null) {
            throw new EntidadeNãoEncontradaException("Não há hospedagem em andamento para o CPF: " + clienteCPF);
        }

        hospedagem.setSaidaReal(LocalDateTime.now());

        long dias = Math.max(1, ChronoUnit.DAYS.between(
                hospedagem.getEntradaReal().toLocalDate(),
                hospedagem.getSaidaReal().toLocalDate()
        ));
        int numDiarias = (int) dias;
        double precoDiaria = hospedagem.getAcomodacao().getPrecoDiaria();
        double valorAcomodacao = numDiarias * precoDiaria;

        List<Consumo> itensConsumidos = consumoService.listarPorHospedagem(hospedagem.getId());
        double valorConsumoTotal = 0.0;
        for (Consumo c : itensConsumidos) {
            valorConsumoTotal += c.getQuantidade() * c.getPrecoUnitario();
        }

        Fatura fatura = new Fatura(hospedagem);
        fatura.setItensConsumidos(itensConsumidos);
        fatura.setValorDiaria(precoDiaria);
        fatura.setNumDiarias(numDiarias);
        fatura.setValorConsumido(valorConsumoTotal);
        fatura.setValorTotal(valorAcomodacao + valorConsumoTotal);
        faturaDao.salvar(fatura);

        hospedagem.setValorTotal(fatura.getValorTotal());
        hospedagem.setStatus(StatusHospedagem.FINALIZADA);
        hospedagem.getAcomodacao().setStatus(StatusAcomodações.DISPONIVEL);

        hospedagemService.atualizar(hospedagem);
        acomodacoesService.atualizar(hospedagem.getAcomodacao());

        return fatura;
    }

    public Fatura realizarConsulta(int hospedagemId) {
        return faturaDao.buscarPorHospedagem(hospedagemId);
    }

}
