package org.YagoSantos.projeto;

import corejava.Console;
import org.YagoSantos.projeto.model.Produto;
import org.YagoSantos.projeto.service.ProdutoService;
import org.YagoSantos.projeto.util.ConexaoFactory;

import java.util.List;

public class PrincipalProduto {
    public static void main(String[] args) {
        ConexaoFactory.criarTabelas();

        ProdutoService produtoService = new ProdutoService();

        String nome;
        double preco;

        boolean continuar = true;
        while(continuar) {
            System.out.println('\n' + "========================================================");
            System.out.println("O que você deseja fazer?");
            System.out.println("1. Cadastrar um produto");
            System.out.println("2. Consultar um produto");
            System.out.println("3. Alterar dados de um produto");
            System.out.println("4. Remover um produto do banco de dados");
            System.out.println("5. Listar todos os produtos");
            System.out.println("6. Voltar");

            int opcao = Console.readInt('\n' + "Digite um número entre 1 e 6:");

            switch (opcao) {
                case 1 -> {
                    nome = Console.readLine('\n' + "Digite o nome do produto:");
                    preco = Console.readDouble('\n' + "Digite o preço do produto:");

                    Produto produto = new Produto(nome, preco);
                    produtoService.cadastrar(produto);
                }

                case 2 -> {
                    int id = Console.readInt('\n' + "Digite o ID do produto que você deseja consultar:");
                    Produto produto = produtoService.buscarPorId(id);

                    if (produto != null) {
                        System.out.println('\n' + "=================DADOS=================");
                        System.out.println("ID: " + produto.getId());
                        System.out.println("Nome: " + produto.getNome());
                        System.out.println("Preço: " + produto.getPreco());
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                }

                case 3 -> {
                    int id = Console.readInt('\n' + "Digite o ID do produto que você deseja alterar:");
                    Produto produto = produtoService.buscarPorId(id);

                    if (produto != null) {
                        nome = Console.readLine('\n' + "Digite o novo nome do produto:");
                        preco = Console.readDouble('\n' + "Digite o novo preço do produto:");

                        produto.setNome(nome);
                        produto.setPreco(preco);
                        produtoService.atualizar(produto);
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                }

                case 4 -> {
                    int id = Console.readInt('\n' + "Digite o ID do produto que você deseja remover:");
                    produtoService.remover(id);
                }

                case 5 -> {
                    List<Produto> produtos = produtoService.listarTodos();
                    if (!produtos.isEmpty()) {
                        System.out.println('\n' + "=================PRODUTOS=================");
                        for (Produto produto : produtos) {
                            System.out.println("ID: " + produto.getId() + ", Nome: " + produto.getNome() + ", Preço: " + produto.getPreco());
                        }
                    } else {
                        System.out.println("Nenhum produto encontrado.");
                    }
                }

                case 6 -> continuar = false;
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
