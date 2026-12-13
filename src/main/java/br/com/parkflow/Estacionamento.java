
package br.com.parkflow;

import java.util.ArrayList;

public class Estacionamento {

    private final ArrayList<Movimentacao> historico = new ArrayList<>();
    private final String[] vagas = new String[10];

    // Status das movimentações
    private enum StatusMovimentacao {
        ATIVA,
        CONCLUIDA
    }

    // Representa uma entrada e sua eventual saída
    private static class Movimentacao {

        private final String placa;
        private final int numeroVaga;
        private StatusMovimentacao status;

        private Movimentacao(String placa, int numeroVaga) {
            this.placa = placa;
            this.numeroVaga = numeroVaga;
            this.status = StatusMovimentacao.ATIVA;
        }
    }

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

        // Melhoria SCRUM-39: informar quando não houver vagas
        if (totalLivres == 0) {
            System.out.println(
                    "Estacionamento lotado! Nenhuma vaga livre."
            );
        }

        System.out.println("Total de vagas livres: " + totalLivres);
    }

    // Exibir vagas livres e ocupadas com totais (US-02)
    public void exibirVagasLivresEOcupadas() {

        int totalLivres = 0;
        int totalOcupadas = 0;

        for (int i = 0; i < vagas.length; i++) {

            if (vagas[i] == null) {
                System.out.println("Vaga " + (i + 1) + " - Livre");
                totalLivres++;
            } else {
                System.out.println(
                        "Vaga " + (i + 1)
                        + " - Ocupada - Placa: " + vagas[i]
                );
                totalOcupadas++;
            }
        }

        System.out.println("Total de vagas livres: " + totalLivres);
        System.out.println("Total de vagas ocupadas: " + totalOcupadas);
    }

    // Verificar se o estacionamento está lotado
    public boolean estaLotado() {

        for (String vaga : vagas) {

            if (vaga == null) {
                return false;
            }
        }

        return true;
    }

    // Registrar veículo com atribuição automática (US-04)
    public void registrarVeiculos(String placa) {

        // Validar a placa
        if (placa == null || placa.isBlank()) {
            System.out.println("Placa inválida!");
            return;
        }

        placa = placa.trim().toUpperCase();

        // Impedir entrada de placa já estacionada
        for (int i = 0; i < vagas.length; i++) {

            if (placa.equals(vagas[i])) {
                System.out.println(
                        "Essa placa já está cadastrada na vaga " + (i + 1)
                );
                return;
            }
        }

        // Verificar lotação
        if (estaLotado()) {
            System.out.println(
                    "Estacionamento lotado! Todas as 10 vagas estão ocupadas."
            );
            return;
        }

        // Atribuir a primeira vaga disponível
        for (int i = 0; i < vagas.length; i++) {

            if (vagas[i] == null) {

                int numeroVaga = i + 1;
                vagas[i] = placa;

                // Criar movimentação com status ATIVA
                historico.add(
                        new Movimentacao(placa, numeroVaga)
                );

                System.out.println("Veículo registrado com sucesso!");
                System.out.println("Vaga atribuída: " + numeroVaga);
                System.out.println("Placa: " + placa);

                return;
            }
        }
    }

    // Registrar saída e concluir a movimentação (US-09)
    public void registrarSaida(String placa) {

        if (placa == null || placa.isBlank()) {
            System.out.println("Placa inválida!");
            return;
        }

        placa = placa.trim().toUpperCase();

        // Localizar o veículo no estacionamento
        for (int i = 0; i < vagas.length; i++) {

            if (placa.equals(vagas[i])) {

                Movimentacao movimentacaoAtiva = null;

                // Buscar a movimentação ativa correspondente
                for (int j = historico.size() - 1; j >= 0; j--) {

                    Movimentacao movimentacao = historico.get(j);

                    if (movimentacao.placa.equals(placa)
                            && movimentacao.numeroVaga == i + 1
                            && movimentacao.status == StatusMovimentacao.ATIVA) {

                        movimentacaoAtiva = movimentacao;
                        break;
                    }
                }

                // Impedir saída sem movimentação ativa
                if (movimentacaoAtiva == null) {
                    System.out.println(
                            "Erro: movimentação ativa não encontrada para esta placa."
                    );
                    return;
                }

                // Atualizar o status para CONCLUIDA
                movimentacaoAtiva.status = StatusMovimentacao.CONCLUIDA;

                // Liberar a vaga
                vagas[i] = null;

                System.out.println(
                        "Veículo de placa " + placa + " retirado."
                );
                System.out.println(
                        "Vaga " + (i + 1) + " liberada."
                );

                return;
            }
        }

        System.out.println("Placa não encontrada.");
    }

    // Exibir histórico com status das movimentações (US-09)
    public void consultarHistorico() {

        if (historico.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
            return;
        }

        System.out.println(
                "=========== HISTÓRICO DE MOVIMENTAÇÃO ==========="
        );

        for (int i = 0; i < historico.size(); i++) {

            Movimentacao movimentacao = historico.get(i);

            String status = movimentacao.status == StatusMovimentacao.ATIVA
                    ? "ATIVA" : "CONCLUÍDA";

            System.out.println(
                    (i + 1)
                    + " - PLACA: " + movimentacao.placa
                    + " | VAGA: " + movimentacao.numeroVaga
                    + " | STATUS: " + status
            );
        }

        System.out.println(
                "================================================"
        );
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
