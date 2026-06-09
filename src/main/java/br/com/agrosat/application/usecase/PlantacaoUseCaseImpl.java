package br.com.agrosat.application.usecase;

import br.com.agrosat.domain.model.Plantacao;
import br.com.agrosat.ports.in.PlantacaoUseCase;
import br.com.agrosat.ports.out.PlantacaoRepository;

import java.util.List;

public class PlantacaoUseCaseImpl implements PlantacaoUseCase {

    private final PlantacaoRepository repository;

    public PlantacaoUseCaseImpl(PlantacaoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void cadastrarPlantacao(String nome, String cultura, double areaHectares) {
        Plantacao plantacao = new Plantacao(null, nome, cultura, areaHectares);
        repository.salvar(plantacao);
    }

    @Override
    public List<Plantacao> listarPlantacoes() {
        return repository.listar();
    }

    @Override
    public Plantacao buscarPlantacao(Long id) {
        return repository.buscarPorId(id);
    }

    @Override
    public void atualizarPlantacao(Long id, String nome, String cultura, double areaHectares) {
        Plantacao plantacao = new Plantacao(id, nome, cultura, areaHectares);
        repository.atualizar(plantacao);
    }

    @Override
    public void deletarPlantacao(Long id) {
        repository.deletar(id);
    }
}