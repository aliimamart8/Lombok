package com.gerenciamentoTarefas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gerenciamentoTarefas.Entities.ItemExecucao;

public interface ItemExecucaoRepository extends JpaRepository<ItemExecucao, Long> {

}
