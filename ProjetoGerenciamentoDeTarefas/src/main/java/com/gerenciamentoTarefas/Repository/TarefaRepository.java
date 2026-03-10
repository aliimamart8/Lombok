package com.gerenciamentoTarefas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gerenciamentoTarefas.Entities.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
