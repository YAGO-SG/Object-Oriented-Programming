package org.YagoSantos.projeto.service;

import org.YagoSantos.projeto.dao.AcomodacoesDao;
import org.YagoSantos.projeto.dao.HospedagemDao;
import org.YagoSantos.projeto.dao.Impl.AcomodacoesDaoImpl;
import org.YagoSantos.projeto.dao.Impl.HospedagemDaoImpl;
import org.YagoSantos.projeto.enums.StatusAcomodações;
import org.YagoSantos.projeto.enums.StatusHospedagem;
import org.YagoSantos.projeto.exception.ErroCadastrarHospedagemException;
import org.YagoSantos.projeto.exception.ErroCheckOutHospedagemException;
import org.YagoSantos.projeto.exception.ImpossívelAlterarHospedagem;
import org.YagoSantos.projeto.model.Hospedagem;

import java.time.LocalDateTime;
import java.util.List;

public class HospedagemService {

    private final HospedagemDao hospedagemDao = new HospedagemDaoImpl();
    private final AcomodacoesDao acomodacoesDao = new AcomodacoesDaoImpl();


    public void cadastrar(Hospedagem hospedagem) {
        Hospedagem hospedagem1 = buscarHospedagem(hospedagem.getCliente().getCPF(), StatusHospedagem.RESERVADA);
        if(hospedagem1 != null) {
            throw new ErroCadastrarHospedagemException("Você já possui uma hospedagem reservada!");
        }
        hospedagem.getAcomodacao().setStatus(StatusAcomodações.INDISPONIVEL);
        acomodacoesDao.atualizar(hospedagem.getAcomodacao());
        hospedagemDao.salvar(hospedagem);
    }


    //Busca apenas hospedagens com status de RESERVADA
    public Hospedagem buscarHospedagem(String clienteCPF, StatusHospedagem status) {
        return hospedagemDao.buscarHospedagem(clienteCPF, status);
    }


    public List<Hospedagem> buscarHistoricoHospedagens(String clienteCPF) {
        return hospedagemDao.buscarHistóricoHospedagens(clienteCPF);
    }


    public void atualizar(Hospedagem hospedagem) {
        if(hospedagem.getStatus().name().equals("EM_ANDAMENTO")
                || hospedagem.getStatus().name().equals("FINALIZADA")
                || hospedagem.getStatus().name().equals("CANCELADA")) {
            throw new ImpossívelAlterarHospedagem("Não é possível alterar uma hospedagem que já está em andamento, finalizada ou cancelada.");
        }

        hospedagemDao.atualizar(hospedagem);
    }


    public void check_in(String clienteCPF) {
        Hospedagem hospedagem = buscarHospedagem(clienteCPF, StatusHospedagem.RESERVADA);

        LocalDateTime check_in_time = LocalDateTime.now(); //Define quando o cliente realmente chegou na acomodação
        hospedagem.setEntradaReal(check_in_time);

        hospedagem.setStatus(StatusHospedagem.EM_ANDAMENTO);//Modifica os status de hospedagem e acomodação
        hospedagem.getAcomodacao().setStatus(StatusAcomodações.OCUPADO);

        acomodacoesDao.atualizar(hospedagem.getAcomodacao());//Atualiza as entidades
        hospedagemDao.atualizar(hospedagem);
    }


    //Realizar a fatura da hospedagem, alterando o status da hospedagem para FINALIZADA e o status da acomodação para DISPONIVEL
    public void check_out(String clienteCPF) {
        Hospedagem hospedagem = buscarHospedagem(clienteCPF, StatusHospedagem.EM_ANDAMENTO);
        if(hospedagem == null) {
            throw new ErroCheckOutHospedagemException("Não é possível realizar o check-out, pois não há hospedagem em andamento para o cliente com CPF: " + clienteCPF);
        }

        LocalDateTime check_out_time = LocalDateTime.now(); //Define quando o cliente realmente saiu da acomodação
        hospedagem.setSaidaReal(check_out_time);

        hospedagem.setStatus(StatusHospedagem.FINALIZADA);
        hospedagem.getAcomodacao().setStatus(StatusAcomodações.DISPONIVEL);

        acomodacoesDao.atualizar(hospedagem.getAcomodacao());
        hospedagemDao.atualizar(hospedagem);
    }

    public void cancelarHospedagem(String clienteCPF) {
        Hospedagem hospedagem = buscarHospedagem(clienteCPF, StatusHospedagem.RESERVADA);
        if(hospedagem == null) {
            throw new ErroCheckOutHospedagemException("Não é possível cancelar a hospedagem, pois não há hospedagem reservada para o cliente com CPF: " + clienteCPF);
        }

        hospedagem.setStatus(StatusHospedagem.CANCELADA);
        hospedagem.getAcomodacao().setStatus(StatusAcomodações.DISPONIVEL);

        acomodacoesDao.atualizar(hospedagem.getAcomodacao());
        hospedagemDao.atualizar(hospedagem);
    }
}
