package br.com.agrosat.adapters.in;

import br.com.agrosat.domain.model.Alerta;
import br.com.agrosat.domain.model.LeituraSatelite;
import br.com.agrosat.domain.model.Plantacao;
import br.com.agrosat.domain.service.AvaliadorRiscoAgricola;
import br.com.agrosat.ports.in.PlantacaoUseCase;

import java.util.Scanner;

public class ConsoleAdapter {

    private final PlantacaoUseCase useCase;
    private final Scanner scanner = new Scanner(System.in);
    private final AvaliadorRiscoAgricola avaliador = new AvaliadorRiscoAgricola();

    public ConsoleAdapter(PlantacaoUseCase useCase) {
        this.useCase = useCase;
    }

    public void iniciar() {
        int opcao;

        do {
            System.out.println("\n=== AGROSAT MONITOR ===");
            System.out.println("1 - Cadastrar plantação");
            System.out.println("2 - Listar platações");
            System.out.println("3 - Buscar plantação por ID");
            System.out.println("4 - Atualizar plantação");
            System.out.println("5 - Deletar plantação");
            System.out.println("6 - Simular leitura de satélite");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> atualizar();
                case 5 -> deletar();
                case 6 -> simularLeitura();
                case 0 -> System.out.println("Encerrando sistema...");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.print("Nome do plantação: ");
        String nome = scanner.nextLine();

        System.out.print("Cultura: ");
        String cultura = scanner.nextLine();

        System.out.print("Área em hectares: ");
        double area = scanner.nextDouble();

        useCase.cadastrarPlantacao(nome, cultura, area);
        System.out.println("Plantação cadastrado com sucesso.");
    }

    private void listar() {
        for (Plantacao plantacao : useCase.listarPlantacoes()) {
            System.out.println(plantacao);
        }
    }

    private void buscar() {
        System.out.print("ID: ");
        Long id = scanner.nextLong();

        Plantacao plantacao = useCase.buscarPlantacao(id);

        if (plantacao == null) {
            System.out.println("Plantação não encontrado.");
        } else {
            System.out.println(plantacao);
        }
    }

    private void atualizar() {
        System.out.print("ID do plantação: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();

        System.out.print("Nova cultura: ");
        String cultura = scanner.nextLine();

        System.out.print("Nova área: ");
        double area = scanner.nextDouble();

        useCase.atualizarPlantacao(id, nome, cultura, area);
        System.out.println("Plantação atualizado.");
    }

    private void deletar() {
        System.out.print("ID do plantação: ");
        Long id = scanner.nextLong();

        useCase.deletarPlantacao(id);
        System.out.println("Plantação deletado.");
    }

    private void simularLeitura() {
        System.out.print("Temperatura: ");
        double temperatura = scanner.nextDouble();

        System.out.print("Umidade do solo: ");
        double umidade = scanner.nextDouble();

        System.out.print("Índice de vegetação: ");
        double vegetacao = scanner.nextDouble();

        LeituraSatelite leitura = new LeituraSatelite(temperatura, umidade, vegetacao);
        Alerta alerta = avaliador.avaliar(leitura);

        System.out.println(alerta.classificar());
    }
}