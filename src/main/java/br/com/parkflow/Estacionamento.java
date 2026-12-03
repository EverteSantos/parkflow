
package br.com.parkflow;

import java.util.ArrayList;

public class Estacionamento {

    private ArrayList<String> historico = new ArrayList<>();
    private String[] vagas = new String[10];

    // Visualizar todas as vagas
    public void visualizarVagas() {

        for (int i = 0; i < vagas.length; i++) {

            if (vagas[i] == null) {
                System.out.println("Vaga " + (i + 1) + " - Livre");
            } else {
                System.out.println("Vaga " + (i + 1) + " - Placa: " + vagas[i]);
            }
        }
    }

    // Consultar apenas vagas livres
    public void consultarVagasLivres() {

        int totalLivres = 0;

        for (int i = 0; i < vagas.length; i++) {

            if (vagas[i] == null) {
                System.out.println("Vaga " + (i + 1) + " - Livre");
                totalLivres++;
            }
        }

        System.out.println("Total de vagas livres: " + totalLivres);
    }

        // Exibir vagas livres e ocupadas
    public void exibirVagasLivresEOcupadas() {

        int totalLivres = 0;
        int totalOcupadas = 0;

        for (int i = 0; i < vagas.length; i++) {

            if (vagas[i] == null) {
                System.out.println("Vaga " + (i + 1) + " - Livre");
                totalLivres++;
            } else {
                System.out.println("Vaga " + (i + 1) + " - Ocupada - Placa: " + vagas[i]);
                totalOcupadas++;
            }
        }

        System.out.println("Total de vagas livres: " + totalLivres);
        System.out.println("Total de vagas ocupadas: " + totalOcupadas);
    }

    public boolean estaLotado() {
        for (String vaga : vagas) {
            if (vaga == null) {
                return false;
            }
        }
        return true;
    }

    // Registrar veículo em uma vaga
    public void registrarVeiculos(String placa, int numeroVaga) {

        if (estaLotado()) {
            System.out.println("Estacionamento lotado! Entrada não permitida.");
            return;
        }

        int indice = numeroVaga - 1;
        if (indice < 0 || indice >= vagas.length) {
            System.out.println("Vaga inexistente!");
            return;
        }

        // Validar a placa
        if (placa == null || placa.isBlank()) {
            System.out.println("Placa inválida!");
            return;
        }

        placa = placa.trim().toUpperCase();

        // Verificar se a placa já está cadastrada
        for (int i = 0; i < vagas.length; i++) {

            if (placa.equals(vagas[i])) {
                System.out.println(
                        "Essa placa já está cadastrada na vaga " + (i + 1)
                );
                return;
            }
        }

        if (vagas[indice] == null) {
            historico.add("ENTRADA | " + placa + " | VAGA | " + numeroVaga);
            vagas[indice] = placa;

            System.out.println("Veículo registrado com sucesso!");
            System.out.println("Vaga: " + numeroVaga);
            System.out.println("Placa: " + placa);
        } else {
            System.out.println("Vaga ocupada!");
            System.out.println("Veículo estacionado: " + vagas[indice]);
        }
    }

    // Registrar saída de veículo
    public void registrarSaida(String placa) {

        if (placa == null || placa.isBlank()) {
            System.out.println("Placa inválida!");
            return;
        }

        placa = placa.trim().toUpperCase();

        for (int i = 0; i < vagas.length; i++) {

            if (placa.equals(vagas[i])) {

                historico.add(
                        "SAÍDA | " + placa + " | VAGA " + (i + 1)
                );

                // Liberar a vaga
                vagas[i] = null;

                System.out.println("Veículo de placa " + placa + " retirado.");
                System.out.println("Vaga " + (i + 1) + " liberada.");

                return;
            }
        }

        System.out.println("Placa não encontrada.");
    }

    // Consultar histórico de movimentações
    public void consultarHistorico() {

        if (historico.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
            return;
        }

        System.out.println("=========== HISTÓRICO DE MOVIMENTAÇÃO ===========");

        for (int i = 0; i < historico.size(); i++) {
            System.out.println((i + 1) + " - " + historico.get(i));
        }

        System.out.println("================================================");
    }

    // Consultar veículo pela placa
    public void consultarVeiculo(String placa) {

        if (placa == null || placa.isBlank()) {
            System.out.println("Placa inválida!");
            return;
        }

        placa = placa.trim().toUpperCase();

        for (int i = 0; i < vagas.length; i++) {

            if (placa.equals(vagas[i])) {
                System.out.println("Veículo encontrado!");
                System.out.println("Placa: " + placa);
                System.out.println("Vaga: " + (i + 1));
                return;
            }
        }

        System.out.println("Veículo não encontrado.");
    }
}
