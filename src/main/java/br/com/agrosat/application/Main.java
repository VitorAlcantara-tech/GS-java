package br.com.agrosat.application;

import br.com.agrosat.adapters.in.ConsoleAdapter;
import br.com.agrosat.adapters.out.PlantacaoRepositoryH2;
import br.com.agrosat.application.usecase.PlantacaoUseCaseImpl;
import br.com.agrosat.ports.in.PlantacaoUseCase;
import org.h2.tools.Server;

import java.sql.Connection;
import java.sql.DriverManager;

public class Main {

    public static void main(String[] args) throws Exception {

        Server.createWebServer(
                "-web",
                "-webAllowOthers",
                "-webPort",
                "8082"
        ).start();

        Connection connection = DriverManager.getConnection(
                "jdbc:h2:./database/agrosatdb",
                "sa",
                ""
        );

        PlantacaoRepositoryH2 repository = new PlantacaoRepositoryH2(connection);
        repository.criarTabela();

        PlantacaoUseCase useCase = new PlantacaoUseCaseImpl(repository);

        ConsoleAdapter console = new ConsoleAdapter(useCase);

        System.out.println("H2 Console disponível em: http://localhost:8082");
        System.out.println("JDBC URL: jdbc:h2:./database/agrosatdb");

        console.iniciar();
    }
}