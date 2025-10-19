package br.com.rochadev.atividade_pratica.services;

import br.com.rochadev.atividade_pratica.model.Tarefa;
import java.util.List;
import java.util.Optional;

public interface TarefaService {

    Tarefa criarTarefa(Tarefa tarefa);

    List<Tarefa> listarTodas();

    Optional<Tarefa> buscarPorId(Long id);

    Tarefa atualizarTarefa(Long id, Tarefa detalhesTarefa);

    void deletarTarefa(Long id);
}