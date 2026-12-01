package org.YagoSantos.projeto;

import corejava.Console;
import org.YagoSantos.projeto.enums.StatusAcomodações;
import org.YagoSantos.projeto.enums.TiposAcomodações;
import org.YagoSantos.projeto.model.Acomodacoes;
import org.YagoSantos.projeto.service.AcomodacoesService;
import org.YagoSantos.projeto.util.ConexaoFactory;

public class PrincipalAcomodacoes {

    public static void main(String[] args) {
        ConexaoFactory.criarTabelas();

        AcomodacoesService acomodacoesService = new AcomodacoesService();

        int numeroQuarto;
        double preco;
        int capacidade;
        StatusAcomodações status;
        TiposAcomodações tipo;

        boolean continua = true;

        while(continua) {
            System.out.println('\n' + "========================================================");
            System.out.println("O que você deseja fazer?");
            System.out.println("1. Cadastrar uma acomodação;");
            System.out.println("2. Consultar uma acomodação;");
            System.out.println("3. Alterar dados de uma acomodação;");
            System.out.println("4. Remover uma acomodação do banco de dados;");
            System.out.println("5. Listar todas as acomodações;");
            System.out.println("6. Listar todas as acomodações por status;");
            System.out.println("7. Voltar;");

            int opcao = Console.readInt('\n' + "Digite um número entre 1 e 7:");

            switch(opcao) {

                case 1 -> {
                    numeroQuarto = Console.readInt("Digite o número do quarto: ");
                    preco = Console.readDouble("Digite o preço da diaria do quarto: ");
                    capacidade = Console.readInt("Digite a capacidade máxima do quarto: ");

                    System.out.println('\n' + "selecione o tipo de acomodação terá este quarto: ");
                    System.out.println("1. Simples");
                    System.out.println("2. Duplo");
                    System.out.println("3. Família");
                    System.out.println("4. Suite");

                    int opcao2 = Console.readInt("Escolha uma opção: ");
                    switch (opcao2) {
                        case 1 -> {
                            tipo = TiposAcomodações.SIMPLES;
                        }
                        case 2 -> {
                            tipo = TiposAcomodações.DUPLO;
                        }
                        case 3 -> {
                            tipo = TiposAcomodações.FAMILIA;
                        }
                        case 4 -> {
                            tipo = TiposAcomodações.SUITE;
                        }

                        default -> {
                            System.out.println("opção digitada invalida!");
                            throw new IllegalArgumentException("opção invalida!");
                        }
                    }

                    status = StatusAcomodações.DISPONIVEL;

                    Acomodacoes acomodacoes = new Acomodacoes(numeroQuarto, preco, capacidade, status, tipo);

                    acomodacoesService.cadastrar(acomodacoes);

                    System.out.println('\n' + "Acomodação cadastrada com sucesso!");
                }

                case 2 -> {
                    numeroQuarto = Console.readInt("Digite o número do quarto para consulta: ");

                    Acomodacoes acomodacoes = acomodacoesService.recuperar(numeroQuarto);

                    System.out.println('\n' + "===================DADOS===================");
                    System.out.println("Numero do quarto: " + acomodacoes.getNumeroQuarto());
                    System.out.println("diaria: " + "R$ " + acomodacoes.getPrecoDiaria());
                    System.out.println("Capacidade máxima: " + acomodacoes.getCapacidade() + " pessoas");
                    System.out.println("Tipo: " + acomodacoes.getTipo());
                    System.out.println("Status: " + acomodacoes.getStatus());
                }

                case 3 -> {
                    numeroQuarto = Console.readInt("Digite o número do quarto para alteração dos dados");

                    Acomodacoes acomodacoes = acomodacoesService.recuperar(numeroQuarto);

                    System.out.println("1. Diaria");
                    System.out.println("2. Capacidade");
                    System.out.println("3. Tipo");
                    System.out.println("4. Status");
                    int opcao3 = Console.readInt("Digite qual dado você deseja alterar: ");

                    switch (opcao3) {
                        case 1 -> {
                            double valor = Console.readDouble("Digite o novo preço da diaria: ");
                            acomodacoes.setPrecoDiaria(valor);
                        }
                        case 2 -> {
                            int valor = Console.readInt("Digite o novo valor de capacidade: ");
                            acomodacoes.setCapacidade(valor);
                        }
                        case 3 -> {
                            System.out.println("1. Simples");
                            System.out.println("2. Duplo");
                            System.out.println("3. Família");
                            System.out.println("4. Suite");

                            int opcao4 = Console.readInt("Escolha uma opção: ");
                            switch (opcao4) {
                                case 1 -> {
                                    acomodacoes.setTipo(TiposAcomodações.SIMPLES);
                                }
                                case 2 -> {
                                    acomodacoes.setTipo(TiposAcomodações.DUPLO);
                                }
                                case 3 -> {
                                    acomodacoes.setTipo(TiposAcomodações.FAMILIA);
                                }
                                case 4 -> {
                                    acomodacoes.setTipo(TiposAcomodações.SUITE);
                                }

                                default -> {
                                    System.out.println("opção digitada invalida!");
                                    throw new IllegalArgumentException("opção invalida!");
                                }
                            }
                        }
                        case 4 -> {
                            System.out.println("1. Disponível");
                            System.out.println("2. Ocupado");
                            System.out.println("3. Manutenção");

                            int opcao5 = Console.readInt("Escolha uma opção: ");
                            switch (opcao5) {
                                case 1 -> {
                                    acomodacoes.setStatus(StatusAcomodações.DISPONIVEL);
                                }
                                case 2 -> {
                                    acomodacoes.setStatus(StatusAcomodações.OCUPADO);
                                }
                                case 3 -> {
                                    acomodacoes.setStatus(StatusAcomodações.MANUTENCAO);
                                }

                                default -> {
                                    System.out.println("opção digitada invalida!");
                                    throw new IllegalArgumentException("opção invalida!");
                                }
                            }
                        }
                    }
                    acomodacoesService.atualizar(acomodacoes);
                }

                case 4 -> {
                    numeroQuarto = Console.readInt("Digite o número do quarto a ser removido do banco de dados: ");
                    acomodacoesService.remover(numeroQuarto);
                }

                case 5 -> {
                    System.out.println('\n' + "===================LISTA DE ACOMODAÇÕES===================");
                    for(Acomodacoes acomodacoes : acomodacoesService.recuperarTodos()) {
                        System.out.println("Numero do quarto: " + acomodacoes.getNumeroQuarto());
                        System.out.println("diaria: " + "R$ " + acomodacoes.getPrecoDiaria());
                        System.out.println("Capacidade máxima: " + acomodacoes.getCapacidade() + " pessoas");
                        System.out.println("Tipo: " + acomodacoes.getTipo());
                        System.out.println("Status: " + acomodacoes.getStatus());
                        System.out.println('\n' + "========================================================");
                    }
                }

                case 6 -> {
                    System.out.println("1. Disponíveis");
                    System.out.println("2. Ocupadas");
                    System.out.println("3. Manutenção");

                    int opcao6 = Console.readInt("Escolha uma opção: ");

                    if(opcao6 == 1) {
                        status = StatusAcomodações.DISPONIVEL;
                    } else if (opcao6 == 2) {
                        status = StatusAcomodações.OCUPADO;
                    } else if (opcao6 == 3) {
                        status = StatusAcomodações.MANUTENCAO;
                    } else {
                        System.out.println("opção digitada invalida!");
                        throw new IllegalArgumentException("opção invalida!");
                    }

                    System.out.println('\n' + "===================LISTA DE ACOMODAÇÕES===================");
                    for(Acomodacoes acomodacoes : acomodacoesService.listarStatus(status.name())) {
                        System.out.println("Numero do quarto: " + acomodacoes.getNumeroQuarto());
                        System.out.println("diaria: " + "R$ " + acomodacoes.getPrecoDiaria());
                        System.out.println("Capacidade máxima: " + acomodacoes.getCapacidade() + " pessoas");
                        System.out.println("Tipo: " + acomodacoes.getTipo());
                        System.out.println("Status: " + acomodacoes.getStatus());
                        System.out.println('\n' + "========================================================");
                    }
                }
                case 7 -> {
                    continua = false;
                }

                default -> System.out.println("Opção de entrada invalda");
            }

        }
    }
}
