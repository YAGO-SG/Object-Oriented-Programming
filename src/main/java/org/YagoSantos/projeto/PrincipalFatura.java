package org.YagoSantos.projeto;

import corejava.Console;
import org.YagoSantos.projeto.model.Consumo;
import org.YagoSantos.projeto.model.Fatura;
import org.YagoSantos.projeto.model.Hospedagem;
import org.YagoSantos.projeto.service.FaturaService;
import org.YagoSantos.projeto.util.ConexaoFactory;

import java.time.format.DateTimeFormatter;

public class PrincipalFatura {

    public static void main(Fatura fatura) {
        ConexaoFactory.criarTabelas();

        FaturaService faturaService = new FaturaService();

        boolean continuar = true;

        while(continuar) {
            System.out.println("O que você deseja fazer: ");
            System.out.println("1. Consultar fatura");
            System.out.println("2. Consultar faturas anteriores");
            System.out.println("3. Pagar Fatura");
            System.out.println("4. Voltar");

            int opcao = Console.readInt('\n' + "Escolha uma opção valida para continuarmos: ");
            switch (opcao) {
                case 1 -> {
                    if(fatura == null) {
                        System.out.println('\n' + "Hospedagem já finalizada! Tente consultar pelo histórico de Faturas");
                        break;
                    }
                    System.out.println(fatura.toString());
                }

                case 2 -> {
                    int id = Console.readInt('\n' + "Digite o id da hospedagem: ");
                    Fatura fatura1 = faturaService.realizarConsulta(id);
                    System.out.println(fatura1.toString());
                }

                case 4 -> {
                    continuar = false;
                }
            }
        }
    }
}
