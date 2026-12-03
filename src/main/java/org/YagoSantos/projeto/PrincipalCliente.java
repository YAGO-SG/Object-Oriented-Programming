package org.YagoSantos.projeto;

import corejava.Console;
import org.YagoSantos.projeto.model.Cliente;
import org.YagoSantos.projeto.service.ClienteService;
import org.YagoSantos.projeto.util.ConexaoFactory;

import java.util.Collection;
import java.util.List;

public class PrincipalCliente {
    public static void main() {

        ConexaoFactory.criarTabelas();

        ClienteService clienteService = new ClienteService();

        String nome;
        String endereco;
        String telefone;
        String email;
        String cpf;

        boolean continua = true;

        while(continua) {
            System.out.println('\n' + "========================================================");
            System.out.println("O que você deseja fazer?");
            System.out.println("1. Cadastrar um cliente");
            System.out.println("2. Consultar um cliente");
            System.out.println("3. Alterar dados de um cliente");
            System.out.println("4. Remover um cliente do banco de dados");//Deve remover todo o historico de hospedagem deste cliente
            System.out.println("5. Listar todos os clientes por nome");
            System.out.println("6. Voltar");

            int opcao = Console.readInt('\n' + "Digite um número entre 1 e 6:");

            switch (opcao){
                case 1 -> {
                    nome = Console.readLine('\n' + "Digite o nome do cliente");
                    endereco = Console.readLine('\n' + "Digite o endereço do cliente");
                    telefone = Console.readLine('\n' + "Digite o telefone do cliente");
                    email = Console.readLine('\n' + "Digite o email do cliente");
                    cpf = Console.readLine('\n' + "Digite o cpf do cliente");

                    Cliente cliente = new Cliente(nome, endereco, telefone, email, cpf);

                    clienteService.cadastrar(cliente);
                }

                case 2 -> {
                    cpf = Console.readLine('\n' + "Digite o CPF do cliente que você deseja consultar: ");

                    Cliente cliente = clienteService.buscarPorId(cpf);

                    System.out.println('\n' + "=================DADOS=================");
                    System.out.println("Nome: " + cliente.getNome());
                    System.out.println("Endereço: " + cliente.getEndereco());
                    System.out.println("Telefone: " + cliente.getTelefone());
                    System.out.println("E-Mail: " + cliente.getEmail());
                }

                case 3 -> {
                    cpf = Console.readLine('\n' + "Digite o cpf do cliente a ser alterado");
                    Cliente cliente = clienteService.buscarPorId(cpf);

                    System.out.println('\n' + "qual alteração você deseja fazer nos dados do cliente?");
                    System.out.println('\n' + "1. Nome");
                    System.out.println('\n' + "2. Endereço");
                    System.out.println('\n' + "3. Telefone");
                    System.out.println('\n' + "4. E-Mail");
                    int opcao2 = Console.readInt('\n' + "insira a opção");

                    switch(opcao2) {
                        case 1 -> {
                            nome = Console.readLine('\n' + "Digite o novo nome: ");
                            cliente.setNome(nome);
                        }
                        case 2 -> {
                            endereco = Console.readLine('\n' + "Digite o novo endereço: ");
                            cliente.setEndereco(endereco);
                        }
                        case 3 -> {
                            telefone = Console.readLine('\n' + "Digite o novo telefone: ");
                            cliente.setTelefone(telefone);
                        }
                        case 4 -> {
                            email = Console.readLine('\n' + "Digite o novo E-Mail: ");
                            cliente.setEmail(email);
                        }
                    }
                    clienteService.atualizar(cliente);
                }

                case 4-> {
                    cpf = Console.readLine('\n' + "Digite o CPF do cliente a ser removido do banco de dados: ");

                    String opcao3 = Console.readLine("A remoção do cliente ao banco de dados irá remover todo o histórico de hospedagem deste cliente. Deseja continuar?(s/n)");
                    if(opcao3.equals("s")) {
                        clienteService.remover(cpf);
                        System.out.println("Cliente removido com sucesso!");
                    }
                }

                case 5 -> {
                    List<Cliente> clientes = clienteService.listarTodos();
                    for (Cliente cliente1: clientes) {
                        System.out.println(cliente1.toString());
                    }
                }

                case 6 -> {
                    continua = false;
                }

                default -> System.out.println("opção de entrada invalida");
            }
        }
    }
}
