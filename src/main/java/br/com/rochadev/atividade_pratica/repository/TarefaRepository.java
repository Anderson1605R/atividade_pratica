package br.com.rochadev.atividade_pratica.repository;

import br.com.rochadev.atividade_pratica.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}