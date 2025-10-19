package br.com.rochadev.atividade_pratica.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tarefas")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "responsavel", nullable = false)
    private String responsavel;

    @Column(name = "data_entrega")
    private LocalDate dataEntrega;

    @Column(name = "tarefa", nullable = false)
    private String tarefa; // Usado para armazenar o Nome da Tarefa


    public Tarefa() {
    }

 
    public Tarefa(String responsavel, LocalDate dataEntrega, String tarefa) {
        this.responsavel = responsavel;
        this.dataEntrega = dataEntrega;
        this.tarefa = tarefa;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public String getTarefa() {
        return tarefa;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public void setTarefa(String tarefa) {
        this.tarefa = tarefa;
    }
}