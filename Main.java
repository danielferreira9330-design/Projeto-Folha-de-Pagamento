
package FolhadePagamento;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Colaborador> colaboradores = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Cadastrar Colaborador Padrão");
            System.out.println("2. Cadastrar Colaborador Comissionado");
            System.out.println("3. Cadastrar Colaborador de Produção");
            System.out.println("4. Gerar Folha de Pagamento");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir quebra de linha

            switch (opcao) {
                case 1:
                    System.out.println("\n>> Cadastrar Colaborador Padrão");
                    System.out.print("Nome: ");
                    String nomePadrao = scanner.nextLine();
                    System.out.print("Matrícula: ");
                    String matriculaPadrao = scanner.nextLine();

                    colaboradores.add(new Padrao(nomePadrao, matriculaPadrao));
                    System.out.println("Colaborador Padrão cadastrado!");
                    break;

                case 2:
                    System.out.println("\n>> Cadastrar Colaborador Comissionado");
                    System.out.print("Nome: ");
                    String nomeComissionado = scanner.nextLine();
                    System.out.print("Matrícula: ");
                    String matriculaComissionado = scanner.nextLine();
                    System.out.print("Valor das Vendas: ");
                    double valorVendas = scanner.nextDouble();
                    System.out.print("Percentual de Comissão: ");
                    double percentualComissao = scanner.nextDouble();
                    scanner.nextLine();

                    colaboradores.add(new Comissionado(nomeComissionado, matriculaComissionado, valorVendas, percentualComissao));
                    System.out.println("Colaborador Comissionado cadastrado!");
                    break;

                case 3:
                    System.out.println("\n>> Cadastrar Colaborador de Produção");
                    System.out.print("Nome: ");
                    String nomeProducao = scanner.nextLine();
                    System.out.print("Matrícula: ");
                    String matriculaProducao = scanner.nextLine();
                    System.out.print("Quantidade de Peças Produzidas: ");
                    int quantidadePecas = scanner.nextInt();
                    System.out.print("Valor por Peça: ");
                    double valorPorPeca = scanner.nextDouble();
                    scanner.nextLine();

                    colaboradores.add(new Producao(nomeProducao, matriculaProducao, quantidadePecas, valorPorPeca));
                    System.out.println("Colaborador de Produção cadastrado!");
                    break;

                case 4:
                    System.out.println("\n=== FOLHA DE PAGAMENTO ===");
                    if (colaboradores.isEmpty()) {
                        System.out.println("Nenhum colaborador cadastrado.");
                    } else {
                        for (Colaborador colaborador : colaboradores) {
                            colaborador.exibirInformacoes();
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }
}