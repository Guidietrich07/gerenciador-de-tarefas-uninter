package br.com.guilhermedietrich.organizador_tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.guilhermedietrich.organizador_tarefas.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    
}