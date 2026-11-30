package org.YagoSantos.projeto.service;

import org.YagoSantos.projeto.dao.ClienteDao;
import org.YagoSantos.projeto.dao.Impl.ClienteDaoImpl;
import org.YagoSantos.projeto.exception.EntidadeNãoDeletadaException;
import org.YagoSantos.projeto.model.Cliente;
import org.YagoSantos.projeto.util.ConexaoFactory;

import java.sql.SQLException;
import java.util.List;

public class ClienteService {

    private final ClienteDao clienteDao = new ClienteDaoImpl();

    public void cadastrar(Cliente cliente) {
        Cliente cliente2 = clienteDao.buscarPorId(cliente.getCPF());
        if(cliente2 != null){
            System.out.println("este usuário já esta cadastrado no nosso sistema");
        } else {
            clienteDao.salvar(cliente);
        }
    }

    public void remover(String cpf) {
        clienteDao.deletar(cpf);
    }

    public Cliente buscarPorId(String cpf) {
        return clienteDao.buscarPorId(cpf);
    }

    public List<Cliente> listarTodos() {
        return clienteDao.listarTodos();
    }

    public void atualizar(Cliente cliente) {
        clienteDao.atualizar(cliente);
    }
}
