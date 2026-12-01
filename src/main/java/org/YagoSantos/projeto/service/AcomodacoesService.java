package org.YagoSantos.projeto.service;

import org.YagoSantos.projeto.dao.AcomodacoesDao;
import org.YagoSantos.projeto.dao.Impl.AcomodacoesDaoImpl;
import org.YagoSantos.projeto.model.Acomodacoes;

import java.util.List;

public class AcomodacoesService {

    private static AcomodacoesDao acomodacoesDao = new AcomodacoesDaoImpl();

    public void cadastrar(Acomodacoes acomodacao) {
        if(acomodacao == null) {
            throw new IllegalArgumentException("Acomodação não pode ficar vazio!");
        }
        if(acomodacao.getPrecoDiaria() < 0) {
            throw new IllegalArgumentException("Valor da acomodação deve ser maior que zero");
        }
        if(acomodacao.getNumeroQuarto() < 0) {
            throw new IllegalArgumentException("O número do quarto deve ser maior que zero");
        }

        Acomodacoes teste = recuperar(acomodacao.getNumeroQuarto());

        if(teste == null) {
            acomodacoesDao.salvar(acomodacao);
        }
    }

    public Acomodacoes recuperar(int id) {
        return acomodacoesDao.buscarPorId(id);
    }

    public void remover(int id) {
        acomodacoesDao.deletar(id);
    }

    public List<Acomodacoes> recuperarTodos() {
        return acomodacoesDao.listarTodos();
    }

    public void atualizar(Acomodacoes acomodacoes) {
        acomodacoesDao.atualizar(acomodacoes);
    }

    public List<Acomodacoes> listarStatus(String status) {
        return acomodacoesDao.listarStatus(status);
    }
}
