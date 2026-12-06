
package br.com.parkflow;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento();

        boolean execucaoMenu = true;

        while (execucaoMenu) {

            System.out.println("""
                    ==================== ParkFlow ====================
                            1 - Consultar vagas
                            2 - Consultar vagas livres
                            3 - Registrar veículo
                            4 - Retirar veículo
                            5 - Consultar veículo pela placa
                            6 - Consultar histórico de movimentação
                            7 - Exibir vagas livres e ocupadas
                            0 - Sair
                    ==================================================
                    """);

            System.out.print("Escolha uma opção: ");
            String entrarOpcao = scanner.nextLine().trim();

            // Validar opção vazia
            if (entrarOpcao.isEmpty()) {
                System.out.println("Erro! Digite uma opção válida.");
                continue;
            }

            int opcao;

            // Validar opção numérica
            try {
                opcao = Integer.parseInt(entrarOpcao);

            } catch (NumberFormatException e) {
                System.out.println("Erro! Digite apenas números.");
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
                    System.out.print("Digite a placa do veículo: ");
                    String placa = scanner.nextLine().trim();

                    if (placa.isEmpty()) {
                        System.out.println(
                                "Campo em branco, tente novamente."
                        );
                        break;
                    }

                    // Registro com atribuição automática
                    estacionamento.registrarVeiculos(placa);
                    break;

                case 4:
                    System.out.print("Digite a placa do veículo: ");
                    String placaSaida = scanner.nextLine().trim();

                    if (placaSaida.isEmpty()) {
                        System.out.println(
                                "Campo em branco, tente novamente."
                        );
                        break;
                    }

                    estacionamento.registrarSaida(placaSaida);
                    break;

                case 5:
                    System.out.print("Digite a placa: ");
                    String placaConsulta = scanner.nextLine().trim();

                    if (placaConsulta.isEmpty()) {
                        System.out.println(
                                "Campo em branco, tente novamente."
                        );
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
                    System.out.println("Encerrando o ParkFlow...");
                    execucaoMenu = false;
                    break;

                default:
                    System.out.println(
                            "Opção inválida! Escolha entre 0 e 7."
                    );
                    break;
            }
        }

        scanner.close();
    }
}
