package org.YagoSantos.projeto;

import corejava.Console;
import org.YagoSantos.projeto.enums.StatusHospedagem;
import org.YagoSantos.projeto.model.Consumo;
import org.YagoSantos.projeto.model.Hospedagem;
import org.YagoSantos.projeto.model.Produto;
import org.YagoSantos.projeto.service.ClienteService;
import org.YagoSantos.projeto.service.ConsumoService;
import org.YagoSantos.projeto.service.HospedagemService;
import org.YagoSantos.projeto.service.ProdutoService;
import org.YagoSantos.projeto.util.ConexaoFactory;

import java.util.List;

public class PrincipalConsumo {

    public static void main() {
        ConexaoFactory.criarTabelas();

        ConsumoService consumoService = new ConsumoService();
        ClienteService clienteService = new ClienteService();
        ProdutoService produtoService = new ProdutoService();
        HospedagemService hospedagemService = new HospedagemService();

        Produto produto;
        Hospedagem hospedagem;
        int quantidade;
        double precoUni;

        boolean continuar = true;

        while(continuar) {
            System.out.println('\n' + "========================================================");
            System.out.println("O que você deseja fazer?");
            System.out.println("1. Lançar um Consumo");
            System.out.println("2. Voltar");

            int opcao = Console.readInt('\n' + "Digite a opção desejada: ");

            switch (opcao) {
                case 1 -> {
                    String cpf = Console.readLine("Digite o CPF do cliente que deseja registrar o consumo: ");

                    Hospedagem hospedagem1 = hospedagemService.buscarHospedagem(cpf, StatusHospedagem.EM_ANDAMENTO);
                    if(hospedagem1 == null) {
                        System.out.println('\n' + "não é possível adicionar consumo a uma hospedagem que não esteja em andamento!");
                        break;
                    };

                    List<Produto> produtos = produtoService.listarTodos();

                    System.out.println("======= Lista de Produtos =======");
                    for (Produto produto1: produtos) {
                        System.out.println("ID: " + produto1.getId() + ",   " + produto1.getNome() + ", R$ " + produto1.getPreco());
                    }

                    int idProduto = Console.readInt("Digite o ID do produto que deseja: ");

                    Produto produto1 = produtoService.buscarPorId(idProduto);

                    quantidade = Console.readInt("Digite a quantidade desejada: ");

                    Consumo consumo = new Consumo(produto1, hospedagem1, quantidade, produto1.getPreco());

                    consumoService.cadastrar(consumo);
                }

                case 2 -> {
                    continuar = false;
                }

                default -> System.out.println('\n' + "opção escolhida invalida! Digite uma opção válida ");
            }
        }
    }
}
