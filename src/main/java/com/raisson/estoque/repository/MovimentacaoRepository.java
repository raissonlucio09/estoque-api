package com.raisson.estoque.repository;

import com.raisson.estoque.model.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    List<Movimentacao> findByProdutoIdOrderByDataMovimentacaoDesc(Long produtoId);

    List<Movimentacao> findAllByOrderByDataMovimentacaoDesc();
}
