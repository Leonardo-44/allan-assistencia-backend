package com.loja.allanassistencia.ordemservico.repository;

import com.loja.allanassistencia.ordemservico.entity.OrdemServico;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> {

    @Override
    @EntityGraph(attributePaths = "cliente")
    List<OrdemServico> findAll();
}