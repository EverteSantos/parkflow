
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

    public boolean estaLotado() {
        for (String vaga : vagas) {
            if (vaga == null) {
                return false;
            }
        }
        return true;
    }

    // Registrar veículo em uma vaga
    public void registrarVeiculos(String placa) {

        if (estaLotado()) {
            System.out.println("Estacionamento lotado! Todas as 10 vagas estão ocupadas.");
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

        for (int i = 0; i < vagas.length; i++) {
            if(vagas[i] == null) {
                int numVaga = i + 1;

                vagas[i] = placa;
                historico.add("Entrada | " + placa + " | Vaga " + numVaga);

                System.out.println("Veículo registrado");
                System.out.println("Vaga atribuída: " + numVaga);
                System.out.println("Placa: " + placa);
                return;
            }
        }
    }

    // Registrar saída de veículo
    public void registrarSaida(String placa) {

        // Validar a placa
        if (placa == null || placa.isBlank()) {
            System.out.println("Placa inválida!");


            return;
        }

        placa = placa.trim().toUpperCase();

        // Procurar a placa no estacionamento
        for (int i = 0; i < vagas.length; i++) {

            if (placa.equals(vagas[i])) {

                historico.add("SAÍDA | " + placa + " | VAGA " + (i + 1));

                // Liberar a vaga
                vagas[i] = null;

                System.out.println("Veículo de placa " + placa + " retirado.");
                System.out.println("Vaga " + (i + 1) + " liberada.");


                return;
            }
        }

        System.out.println("Placa não encontrada.");
    }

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
