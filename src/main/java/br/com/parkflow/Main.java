package br.com.parkflow;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Estacionamento estacionamento = new Estacionamento();

        System.out.println("""
        ====================ParkFlow========================
                1 - Consultar vagas
                2 - Consultar vagas livres
                3 - Registrar veículo
                4 - Retirar veículo
                5 - Consultar veículo pela placa
                6 - Consultar histórico de movimentação
                0 - Sair
        ====================================================
                        """);

        int opcao = scanner.nextInt();

        switch (opcao){
            case 1:
                estacionamento.visualizarVagas();
                break;

            case 2:
                estacionamento.consultarVagasLivres();
                break;

            case 3:
                System.out.print("Digite a placa do veículo: ");
                String placa = scanner.nextLine();

                System.out.print("Digite o número da vaga: ");
                int numeroVaga = scanner.nextInt();
                scanner.nextLine();

                estacionamento.registrarVeiculos(placa, numeroVaga);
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
        }

    }
}