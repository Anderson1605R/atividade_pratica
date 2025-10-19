package br.com.rochadev.atividade_pratica.services;

import br.com.rochadev.atividade_pratica.model.Tarefa;
import br.com.rochadev.atividade_pratica.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaServiceImpl implements TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Override
    public Tarefa criarTarefa(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    @Override
    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    @Override
    public Optional<Tarefa> buscarPorId(Long id) {
        return tarefaRepository.findById(id);
    }

    @Override
    public Tarefa atualizarTarefa(Long id, Tarefa detalhesTarefa) {
        // Busca a tarefa existente ou lança uma exceção
        return tarefaRepository.findById(id)
            .map(tarefaExistente -> {
                // Atualiza os campos do objeto existente com os novos detalhes
                tarefaExistente.setTarefa(detalhesTarefa.getTarefa()); 
                tarefaExistente.setResponsavel(detalhesTarefa.getResponsavel());
                tarefaExistente.setDataEntrega(detalhesTarefa.getDataEntrega());
                
                // Salva e retorna o objeto atualizado
                return tarefaRepository.save(tarefaExistente);
            })
            .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com ID: " + id)); 
    }

    @Override
    public void deletarTarefa(Long id) {
        if (!tarefaRepository.existsById(id)) {
             throw new RuntimeException("Tarefa não encontrada com ID: " + id);
        }
        tarefaRepository.deleteById(id);
    }
}