package com.raisson.estoque.service;

import com.raisson.estoque.dto.MovimentacaoRequestDTO;
import com.raisson.estoque.exception.EstoqueInsuficienteException;
import com.raisson.estoque.exception.ProdutoNaoEncontradoException;
import com.raisson.estoque.model.Movimentacao;
import com.raisson.estoque.model.Produto;
import com.raisson.estoque.model.TipoMovimentacao;
import com.raisson.estoque.repository.MovimentacaoRepository;
import com.raisson.estoque.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final ProdutoRepository produtoRepository;

    @Autowired
    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository,
                                ProdutoRepository produtoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.produtoRepository = produtoRepository;
    }

    // Nucleo da regra de negocio do sistema: registra a movimentacao e
    // atualiza automaticamente o saldo do produto dentro da mesma transacao
    @Transactional
    public Movimentacao registrar(MovimentacaoRequestDTO dto) {
        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new ProdutoNaoEncontradoException(dto.getProdutoId()));

        int saldoAnterior = produto.getQuantidade();
        int saldoAtual;

        if (dto.getTipo() == TipoMovimentacao.SAIDA) {
            if (dto.getQuantidade() > saldoAnterior) {
                throw new EstoqueInsuficienteException(produto.getNome(), saldoAnterior, dto.getQuantidade());
            }
            saldoAtual = saldoAnterior - dto.getQuantidade();
        } else {
            saldoAtual = saldoAnterior + dto.getQuantidade();
        }

        // Atualizacao automatica do saldo do produto
        produto.setQuantidade(saldoAtual);
        produtoRepository.save(produto);

        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setProduto(produto);
        movimentacao.setTipo(dto.getTipo());
        movimentacao.setQuantidade(dto.getQuantidade());
        movimentacao.setSaldoAnterior(saldoAnterior);
        movimentacao.setSaldoAtual(saldoAtual);
        movimentacao.setObservacao(dto.getObservacao());

        return movimentacaoRepository.save(movimentacao);

        // Observacao: produto.estoqueAbaixoDoMinimo() pode ser consultado logo em
        // seguida (ex.: no controller) para decidir se um alerta deve ser exibido
    }

    public List<Movimentacao> listarTodas() {
        return movimentacaoRepository.findAllByOrderByDataMovimentacaoDesc();
    }

    public List<Movimentacao> listarPorProduto(Long produtoId) {
        return movimentacaoRepository.findByProdutoIdOrderByDataMovimentacaoDesc(produtoId);
    }
}
