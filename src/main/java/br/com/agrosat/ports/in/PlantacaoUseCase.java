package br.com.agrosat.ports.in;

import br.com.agrosat.domain.model.Plantacao;
import java.util.List;

public interface PlantacaoUseCase {
    void cadastrarPlantacao(String nome, String cultura, double areaHectares);
    List<Plantacao> listarPlantacoes();
    Plantacao buscarPlantacao(Long id);
    void atualizarPlantacao(Long id, String nome, String cultura, double areaHectares);
    void deletarPlantacao(Long id);
}