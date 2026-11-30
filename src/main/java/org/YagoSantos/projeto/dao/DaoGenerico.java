package org.YagoSantos.projeto.dao;

import java.util.List;

public interface DaoGenerico<T, ID> {
    void salvar(T entidade);

    T buscarPorId(ID id);

    void deletar(ID id);

    List<T> listarTodos();

    void atualizar(T entidade);
}
