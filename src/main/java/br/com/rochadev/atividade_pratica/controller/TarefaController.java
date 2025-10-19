package br.com.rochadev.atividade_pratica.controller;

import br.com.rochadev.atividade_pratica.model.Tarefa;
import br.com.rochadev.atividade_pratica.services.TarefaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

  @Autowired
  private TarefaService tarefaService;

  @PostMapping("/criar")
  public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
    Tarefa novaTarefa = tarefaService.criarTarefa(tarefa);
    return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED);
  }

  @GetMapping
  public List<Tarefa> listarTodas() {
    return tarefaService.listarTodas();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Tarefa> buscarPorId(@PathVariable Long id) {
    Optional<Tarefa> tarefa = tarefaService.buscarPorId(id);
    return tarefa.map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PutMapping("/atualizar/{id}")
  public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa detalhesTarefa) {
    try {
      Tarefa atualizada = tarefaService.atualizarTarefa(id, detalhesTarefa);
      return ResponseEntity.ok(atualizada);
    } catch (RuntimeException e) {
      return ResponseEntity.notFound().build();
    }
  }

  @DeleteMapping("/apagar/{id}")
  public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
    try {
      tarefaService.deletarTarefa(id);
      return ResponseEntity.noContent().build();
    } catch (RuntimeException e) {
      return ResponseEntity.notFound().build();
    }
  }
}