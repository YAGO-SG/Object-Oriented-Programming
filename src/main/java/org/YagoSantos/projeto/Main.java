package org.YagoSantos.projeto;

import corejava.Console;
import org.YagoSantos.projeto.model.Fatura;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        PrincipalCliente principalCliente = new PrincipalCliente();
        PrincipalAcomodacoes principalAcomodacoes = new PrincipalAcomodacoes();
        PrincipalHospedagem principalHospedagem = new PrincipalHospedagem();
        PrincipalProduto principalProduto = new PrincipalProduto();
        PrincipalConsumo principalConsumo = new PrincipalConsumo();
        PrincipalFatura principalFatura = new PrincipalFatura();

        boolean continua = true;

        while (continua) {
            System.out.println("=== Sistema de Gerenciamento de Hotel ===");
            System.out.println("1. Gerenciar Clientes");
            System.out.println("2. Gerenciar Acomodações");
            System.out.println("3. Gerenciar Hospedagens");
            System.out.println("4. Gerenciar Produtos");
            System.out.println("5. Gerenciar Consumo");
            System.out.println("6. Gerenciar Fatura");
            System.out.println("7. Sair");

            int opcao = Console.readInt("Escolha uma opção (1-71): ");
            switch (opcao) {
                case 1 -> {
                    principalCliente.main();
                }

                case 2 -> {
                    principalAcomodacoes.main();
                }

                case 3 -> {
                    principalHospedagem.main();
                }

                case 4 -> {
                    principalProduto.main();
                }

                case 5 -> {
                    principalConsumo.main();
                }

                case 6 -> {
                    Fatura fatura = null;
                    principalFatura.main(fatura);
                }

                case 7 -> {
                    continua = false;
                    System.out.println("Saindo do sistema...");
                    break;
                }

                default -> System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
            }
        }
    }
}
