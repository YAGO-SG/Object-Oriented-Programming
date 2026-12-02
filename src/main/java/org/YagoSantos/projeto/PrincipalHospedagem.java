package org.YagoSantos.projeto;

import corejava.Console;
import org.YagoSantos.projeto.enums.StatusAcomodações;
import org.YagoSantos.projeto.enums.StatusHospedagem;
import org.YagoSantos.projeto.model.Acomodacoes;
import org.YagoSantos.projeto.model.Cliente;
import org.YagoSantos.projeto.model.Hospedagem;
import org.YagoSantos.projeto.service.AcomodacoesService;
import org.YagoSantos.projeto.service.ClienteService;
import org.YagoSantos.projeto.service.HospedagemService;
import org.YagoSantos.projeto.util.ConexaoFactory;

import java.time.LocalDateTime;
import java.util.List;

public class PrincipalHospedagem {

    public static void main() {
        ConexaoFactory.criarTabelas();

        HospedagemService hospedagemService = new HospedagemService();
        ClienteService clienteService = new ClienteService();
        AcomodacoesService acomodacoesService = new AcomodacoesService();

        Cliente cliente;
        Acomodacoes acomodacoes;
        LocalDateTime entradaPrevista;
        LocalDateTime saidaPrevista;

        boolean continuar = true;

        while (continuar) {
            System.out.println('\n' + "========================================================");
            System.out.println("O que você deseja fazer?");
            System.out.println("1. Realizar hospedagem");
            System.out.println("2. Consultar hospedagem de um cliente");
            System.out.println("3. Consultar histórico de hospedagens de um cliente");
            System.out.println("4. Fazer check-in");
            System.out.println("5. Fazer check-out");
            System.out.println("6. Cancelar Hospedagem");
            System.out.println("7. Voltar");

            int opcao = corejava.Console.readInt('\n' + "Digite um número entre 1 e 7:");

            switch (opcao) {
                case 1 -> {
                    String cpf = corejava.Console.readLine('\n' + "Digite seu CPF: ");
                    Hospedagem hospedagemExistente = hospedagemService.buscarHospedagem(cpf, StatusHospedagem.RESERVADA);
                    Hospedagem hospedagemEmAndamento = hospedagemService.buscarHospedagem(cpf, StatusHospedagem.EM_ANDAMENTO);
                    if (hospedagemExistente != null || hospedagemEmAndamento != null) {
                        System.out.println("Você já possui uma hospedagem reservada ou em andamento. Não é possível realizar uma nova hospedagem.");
                        break;
                    }
                    cliente = clienteService.buscarPorId(cpf);
                    if (cliente == null) {
                        System.out.println("Cliente não encontrado. Por favor, cadastre o cliente antes de realizar a hospedagem.");
                        break;
                    }

                    List<Acomodacoes> acomodacoesDisponiveis = acomodacoesService.listarStatus(StatusAcomodações.DISPONIVEL.name());
                    for (Acomodacoes acomodacoes1: acomodacoesDisponiveis) {
                        System.out.println('\n' + "===================== Quarto Nº " + acomodacoes1.getNumeroQuarto() + " =================");
                        System.out.println("Tipo de acomodação: " + acomodacoes1.getTipo());
                        System.out.println("Capcidade: " + acomodacoes1.getCapacidade() + " pessoa(s)");
                        System.out.println("Valor da diária: R$ " + acomodacoes1.getPrecoDiaria());
                        System.out.println("Status: " + acomodacoes1.getStatus());
                    }

                    int numeroQuarto = corejava.Console.readInt('\n' + "Digite o número do quarto desejado: ");
                    acomodacoes = acomodacoesService.recuperar(numeroQuarto);
                    if (acomodacoes == null) {
                        System.out.println("Acomodação não encontrada. Por favor, verifique o número do quarto.");
                        break;
                    }


                    int ano = Console.readInt("Digite o ano de entrada prevista (formato: yyyy): ");
                    int mes = Console.readInt("Digite o mês de entrada prevista (formato: MM): ");
                    int dia = Console.readInt("Digite o dia de entrada prevista (formato: dd): ");
                    int tempoAcomodacao = Console.readInt('\n' + "Digite quantos dias pretende permanecer na acomodação: ");

                    entradaPrevista = LocalDateTime.of(ano, mes, dia, 6, 0);
                    saidaPrevista = entradaPrevista.plusDays(tempoAcomodacao);
                    hospedagemService.cadastrar(new Hospedagem(cliente, acomodacoes, entradaPrevista, saidaPrevista));
                }

                case 2 -> {
                    String cpf = corejava.Console.readLine('\n' + "Digite seu CPF: ");
                    Hospedagem hospedagem = hospedagemService.buscarHospedagem(cpf, StatusHospedagem.RESERVADA);
                    if(hospedagem == null) {
                        hospedagem = hospedagemService.buscarHospedagem(cpf, StatusHospedagem.EM_ANDAMENTO);
                    }
                    if (hospedagem == null) {
                        System.out.println("Nenhuma hospedagem encontrada para o cliente com CPF: " + cpf);
                    } else {
                        System.out.println("Detalhes da hospedagem:");
                        System.out.println("Cliente: " + hospedagem.getCliente().getNome());
                        System.out.println("Acomodação: " + hospedagem.getAcomodacao().getTipo() + " - Quarto Nº " + hospedagem.getAcomodacao().getNumeroQuarto());
                        System.out.println("Entrada prevista: " + hospedagem.getEntradaPrevista());
                        System.out.println("Saída prevista: " + hospedagem.getSaidaPrevista());
                        System.out.println("Status: " + hospedagem.getStatus());
                    }
                }

                case 3 -> {
                    String cpf = Console.readLine('\n' + "Digite seu CPF: ");
                    List<Hospedagem> historicoHospedagens = hospedagemService.buscarHistoricoHospedagens(cpf);
                    if (historicoHospedagens.isEmpty()) {
                        System.out.println("Nenhuma hospedagem encontrada para o cliente com CPF: " + cpf);
                    } else {
                        System.out.println("Histórico de hospedagens:");
                        for (Hospedagem hospedagem : historicoHospedagens) {
                            System.out.println("Cliente: " + hospedagem.getCliente().getNome());
                            System.out.println("Acomodação: " + hospedagem.getAcomodacao().getTipo() + " - Quarto Nº " + hospedagem.getAcomodacao().getNumeroQuarto());
                            System.out.println("Entrada prevista: " + hospedagem.getEntradaPrevista());
                            System.out.println("Saída prevista: " + hospedagem.getSaidaPrevista());
                            System.out.println("Status: " + hospedagem.getStatus());
                            System.out.println("-----------------------------");
                        }
                    }
                }

                case 4 -> {
                    String cpf = Console.readLine('\n' + "Digite seu CPF: ");
                    hospedagemService.check_in(cpf);
                }

                case 5 -> {
                    String cpf = Console.readLine('\n' + "Digite seu CPF: ");
                    hospedagemService.check_out(cpf);
                }

                case 6 -> {
                    String cpf = Console.readLine('\n' + "Digite seu CPF: ");
                    hospedagemService.cancelarHospedagem(cpf);
                }

                case 7 -> {
                    continuar = false;  
                }

                default -> System.out.println("Opção inválida. Por favor, digite um número entre 1 e 7.");
            }
        }
    }

}
