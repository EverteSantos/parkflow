# ParkFlow

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Status](https://img.shields.io/badge/Status-Conclu%C3%ADdo-brightgreen)
![Equipe](https://img.shields.io/badge/Equipe%204-T.I%20Rex-blue)

## Descrição

O **ParkFlow** é um sistema de gerenciamento de estacionamento via console desenvolvido em Java pela **Equipe 4 - T.I Rex** (Jala University). A aplicação permite controlar o fluxo de entrada e saída de veículos, realizar a alocação automática de vagas, consultar a ocupação em tempo real e acompanhar o histórico completo de movimentações da sessão.

### Funcionalidades Principais

* **Consulta Geral e Específica de Vagas:** Visualização do status de todas as 10 vagas disponíveis, filtragem apenas das vagas livres e contagem total de vagas livres e ocupadas.
* **Registro de Entrada com Alocação Automática:** Atribuição automática da primeira vaga livre para o veículo informado, com padronização de placa, bloqueio de placas duplicadas e verificação de lotação máxima.
* **Registro de Saída e Liberação de Vaga:** Localização do veículo estacionado pela placa, liberação imediata da vaga e atualização do status da movimentação de `ATIVA` para `CONCLUÍDA`.
* **Consulta por Placa:** Busca rápida para identificar em qual vaga um veículo ativo está estacionado.
* **Histórico de Movimentação:** Listagem cronológica de todas as entradas e saídas realizadas na sessão, exibindo placa, número da vaga e status atual.
* **Tratamento de Entradas Inválidas:** Validação contra campos em branco e caracteres não numéricos no menu, garantindo que a aplicação não seja encerrada inesperadamente.

---

## Instalação e Requisitos

### Pré-requisitos

* **Java Development Kit (JDK) 17** ou superior instalado (necessário devido ao uso de *Text Blocks* na interface de console).
* **Git** instalado para clonar o repositório.

### Passo a Passo

1. Clone o repositório do projeto:
   ```bash
   git clone https://github.com/EverteSantos/parkflow.git
   ```

2. Acesse a pasta do projeto:
   ```bash
   cd parkflow
   ```

3. Compile os arquivos Java, ajuste o caminho caso os arquivos estejam dentro de `src/`:
   ```bash
   javac -d out src/main/java/br/com/parkflow/*.java
   ```

4. Execute a aplicação:
   ```bash
   java -cp out br.com.parkflow.Main
   ```

---

## Uso

Ao iniciar o sistema, o menu interativo será exibido no terminal:

```text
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
Escolha uma opção:
```

### Exemplo de Fluxo

* **Registrar entrada (Opção `3`):**
  ```text
  Digite a placa do veículo: ABC1234
  Veículo registrado com sucesso!
  Vaga atribuída: 1
  Placa: CAR0001
  ```

* **Registrar saída (Opção `4`):**
  ```text
  Digite a placa do veículo: ABC1234
  Veículo de placa CAR0001 retirado.
  Vaga 1 liberada.
  ```

* **Consultar histórico (Opção `6`):**
  ```text
  =========== HISTÓRICO DE MOVIMENTAÇÃO ===========
  1 - PLACA: CAR0001 | VAGA: 1 | STATUS: CONCLUÍDA
  ================================================
  ```

---

## Roadmap

Melhorias planejadas para futuras versões do ParkFlow:

* Registro de data e hora exatas de entrada e saída nas movimentações.
* App com design próprio e único
* Persistência de dados em arquivo ou banco de dados.
---

## Contribuição

1. Crie uma branch a partir da `main` para a sua funcionalidade ou correção (`git checkout -b feat/nome-da-funcionalidade`).
2. Faça commits claros e descritivos (`git commit -m "feat: adiciona nova funcionalidade"`).
3. Envie a branch para o repositório remoto (`git push origin feat/nome-da-funcionalidade`).
4. Abra um **Merge Request** para revisão por pares antes de integrar à `main`.

---

## Suporte

Em caso de dúvidas, sugestões ou problemas encontrados durante a execução, abra uma **Issue** na aba correspondente deste repositório ou entre em contato diretamente com os integrantes da equipe.

---

## Autores e Agradecimentos

Desenvolvido pela **Equipe 4 - T.I Rex** (Jala University — Cohort 8 / `PT.CSSD-113.GA.T2.26.M3`):

* *Everte dos Santos de Albuquerque - EverteSantos*
* *Gabriel Vertoni Casagrande - VertoniGabriel*
* *Pedro Pereira Gonçalves Sabadi - 21pdr*
* *Saulo Soares da Silva - SauloSilvaaa*

---

## Licença

Este projeto foi desenvolvido para fins acadêmicos no âmbito da Jala University.

---

## Status do Projeto

**Concluído (Versão 1.0)** — Todas as funcionalidades essenciais de controle de vagas, registro de entrada/saída, validações e histórico de sessão foram implementadas e testadas.
