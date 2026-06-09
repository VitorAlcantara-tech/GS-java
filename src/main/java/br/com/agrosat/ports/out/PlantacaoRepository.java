package br.com.agrosat.ports.out;

import br.com.agrosat.domain.model.Plantacao;
import java.util.List;

public interface PlantacaoRepository {
    void salvar(Plantacao plantacao);
    List<Plantacao> listar();
    Plantacao buscarPorId(Long id);
    void atualizar(Plantacao plantacao);
    void deletar(Long id);
}