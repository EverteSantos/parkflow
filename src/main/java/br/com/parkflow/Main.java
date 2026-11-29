
package br.com.parkflow;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento();

        int opcao = -1;

        do {
            System.out.println("""
            ==================== ParkFlow ====================
                    1 - Consultar vagas
                    2 - Consultar vagas livres
                    3 - Registrar veículo
                    4 - Retirar veículo
                    5 - Consultar veículo pela placa
                    6 - Consultar histórico de movimentação
                    0 - Sair
            =================================================
                    """);

            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número.");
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
                    String placa = scanner.nextLine();

                    estacionamento.registrarVeiculos(placa);
                    break;

                case 4:
                    System.out.print("Digite a placa do veículo: ");
                    String placaSaida = scanner.nextLine();

                    estacionamento.registrarSaida(placaSaida);
                    break;

                case 5:
                    System.out.print("Digite a placa: ");
                    String placaConsulta = scanner.nextLine();

                    estacionamento.consultarVeiculo(placaConsulta);
                    break;

                case 6:
                    estacionamento.consultarHistorico();
                    break;

                case 0:
                    System.out.println("Encerrando o ParkFlow...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
}
