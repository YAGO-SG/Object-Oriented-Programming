package org.YagoSantos.projeto.service;

import org.YagoSantos.projeto.dao.Impl.ProdutoDaoImpl;
import org.YagoSantos.projeto.dao.ProdutoDao;
import org.YagoSantos.projeto.model.Produto;

import java.util.List;

public class ProdutoService {

    private static ProdutoDao produtoDao = new ProdutoDaoImpl();

    public void cadastrar(Produto produto) {
        produtoDao.salvar(produto);
    }

    public Produto buscarPorId(int id) {
        return produtoDao.buscarPorId(id);
    }

    public void remover(int id) {
        produtoDao.deletar(id);
    }

    public List<Produto> listarTodos() {
        return produtoDao.listarTodos();
    }

    public void atualizar(Produto produto) {
        produtoDao.atualizar(produto);
    }
}
