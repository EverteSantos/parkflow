
package br.com.parkflow;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento();

        boolean execucaoMenu = true;

        while (execucaoMenu) {
            System.out.println();
            System.out.println("""
                    ====================ParkFlow========================
                            1 - Consultar vagas
                            2 - Consultar vagas livres
                            3 - Registrar veículo
                            4 - Retirar veículo
                            5 - Consultar veículo pela placa
                            6 - Consultar histórico de movimentação
                            7 - Exibir vagas livres e ocupadas
                            0 - Sair
                    ====================================================
                    """);

            String entrarOpcao = scanner.nextLine().trim();

            if (entrarOpcao.isEmpty()) {
                System.out.println("Erro! Por favor, digite uma opção válida");
                continue;
            }

            int opcao;
            try {
                opcao = Integer.parseInt(entrarOpcao);
            } catch (NumberFormatException e) {
                System.out.println("Erro! Apenas números válidos por favor.");
                continue;
            }

            switch (opcao) {
                case 1:
                    estacionamento.visualizarVagas();
                    break;

                case 2:
                    estacionamento.consultarVagasLivres();
                    break;

                case 3:
                    if (estacionamento.estaLotado()) {
                        System.out.println("Estacionamento lotado! Entrada não permitida.");
                        break;
                    }

                    System.out.print("Digite a placa do veículo: ");
                    String placa = scanner.nextLine().trim();

                    if (placa.isEmpty()) {
                        System.out.println("Campo em branco, tente novamente");
                        break;
                    }

                    System.out.print("Digite o número da vaga: ");
                    String entrarVaga = scanner.nextLine().trim();

                    if (entrarVaga.isEmpty()) {
                        System.out.println("Campo em branco, tente novamente");
                        break;
                    }

                    int numeroVaga;
                    try {
                        numeroVaga = Integer.parseInt(entrarVaga);
                    } catch (NumberFormatException e) {
                        System.out.println("Número da vaga inválido! Digite apenas valores numéricos.");
                        break;
                    }

                    estacionamento.registrarVeiculos(placa, numeroVaga);
                    break;

                case 4:
                    System.out.print("Digite a placa do veículo: ");
                    String placaSaida = scanner.nextLine().trim();

                    if (placaSaida.isEmpty()) {
                        System.out.println("Campo em branco, tente novamente");
                        break;
                    }

                    estacionamento.registrarSaida(placaSaida);
                    break;

                case 5:
                    System.out.print("Digite a placa: ");
                    String placaConsulta = scanner.nextLine().trim();

                    if (placaConsulta.isEmpty()) {
                        System.out.println("Campo em branco, tente novamente");
                        break;
                    }
                    estacionamento.consultarVeiculo(placaConsulta);
                    break;

                case 6:
                    estacionamento.consultarHistorico();
                    break;

                case 7:
                    estacionamento.exibirVagasLivresEOcupadas();
                    break;

                case 0:
                    System.out.println("Encerrando programa.");
                    execucaoMenu = false;
                    break;

                default:
                    System.out.println("Opção inválida, escolha entre 0 e 7, tente novamente!");
            }
        }
        scanner.close();
    }
}
