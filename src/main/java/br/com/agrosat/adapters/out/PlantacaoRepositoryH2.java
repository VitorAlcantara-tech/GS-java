package br.com.agrosat.adapters.out;

import br.com.agrosat.domain.model.Plantacao;
import br.com.agrosat.ports.out.PlantacaoRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlantacaoRepositoryH2 implements PlantacaoRepository {

    private final Connection connection;

    public PlantacaoRepositoryH2(Connection connection) {
        this.connection = connection;
    }

    public void criarTabela() throws SQLException {
        Statement stmt = connection.createStatement();

        stmt.execute("""
            CREATE TABLE IF NOT EXISTS talhoes (
                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                nome VARCHAR(255),
                cultura VARCHAR(255),
                area_hectares DOUBLE
            )
        """);
    }

    @Override
    public void salvar(Plantacao plantacao) {
        try {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO talhoes (nome, cultura, area_hectares) VALUES (?, ?, ?)"
            );

            ps.setString(1, plantacao.getNome());
            ps.setString(2, plantacao.getCultura());
            ps.setDouble(3, plantacao.getAreaHectares());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar talhão", e);
        }
    }

    @Override
    public List<Plantacao> listar() {
        List<Plantacao> talhoes = new ArrayList<>();

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM talhoes");

            while (rs.next()) {
                talhoes.add(new Plantacao(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getString("cultura"),
                        rs.getDouble("area_hectares")
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar talhões", e);
        }

        return talhoes;
    }

    @Override
    public Plantacao buscarPorId(Long id) {
        try {
            PreparedStatement ps = connection.prepareStatement(
                    "SELECT * FROM talhoes WHERE id = ?"
            );

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Plantacao(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getString("cultura"),
                        rs.getDouble("area_hectares")
                );
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar talhão", e);
        }
    }

    @Override
    public void atualizar(Plantacao plantacao) {
        try {
            PreparedStatement ps = connection.prepareStatement(
                    "UPDATE talhoes SET nome = ?, cultura = ?, area_hectares = ? WHERE id = ?"
            );

            ps.setString(1, plantacao.getNome());
            ps.setString(2, plantacao.getCultura());
            ps.setDouble(3, plantacao.getAreaHectares());
            ps.setLong(4, plantacao.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar talhão", e);
        }
    }

    @Override
    public void deletar(Long id) {
        try {
            PreparedStatement ps = connection.prepareStatement(
                    "DELETE FROM talhoes WHERE id = ?"
            );

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar talhão", e);
        }
    }
}