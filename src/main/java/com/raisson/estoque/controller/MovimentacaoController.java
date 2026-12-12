package com.raisson.estoque.controller;

import com.raisson.estoque.model.Movimentacao;
import com.raisson.estoque.model.Produto;
import com.raisson.estoque.model.TipoMovimentacao;
import com.raisson.estoque.repository.MovimentacaoRepository;
import com.raisson.estoque.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

// Controller das movimentações: entrada e saída de produtos do estoque.
// Quando registra uma movimentação, o saldo do produto muda junto.
@RestController
@RequestMapping("/api/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoRepository movimentacaoRepository;
    private final ProdutoRepository produtoRepository;

    public MovimentacaoController(MovimentacaoRepository movimentacaoRepository,
                                  ProdutoRepository produtoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.produtoRepository = produtoRepository;
    }

    // Registra uma entrada ou saída e atualiza a quantidade do produto.
    // Exemplo do que enviar:
    // { "produtoId": 2, "tipo": "SAIDA", "quantidade": 2, "observacao": "Venda" }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Movimentacao registrar(@RequestBody Map<String, Object> dados) {
        Long produtoId = Long.valueOf(dados.get("produtoId").toString());
        TipoMovimentacao tipo = TipoMovimentacao.valueOf(dados.get("tipo").toString());
        int quantidade = Integer.parseInt(dados.get("quantidade").toString());
        String observacao = dados.get("observacao") == null ? "" : dados.get("observacao").toString();

        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto nao encontrado"));

        int saldoAnterior = produto.getQuantidade();
        int saldoAtual;

        if (tipo == TipoMovimentacao.SAIDA) {
            // Não deixa sair mais do que tem no estoque
            if (quantidade > saldoAnterior) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Estoque insuficiente");
            }
            saldoAtual = saldoAnterior - quantidade;
        } else {
            saldoAtual = saldoAnterior + quantidade;
        }

        // Atualiza o saldo do produto
        produto.setQuantidade(saldoAtual);
        produtoRepository.save(produto);

        // Salva a movimentação no histórico
        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setProduto(produto);
        movimentacao.setTipo(tipo);
        movimentacao.setQuantidade(quantidade);
        movimentacao.setSaldoAnterior(saldoAnterior);
        movimentacao.setSaldoAtual(saldoAtual);
        movimentacao.setObservacao(observacao);

        return movimentacaoRepository.save(movimentacao);
    }

    // Lista todas as movimentações, da mais nova pra mais antiga
    @GetMapping
    public List<Movimentacao> listarTodas() {
        return movimentacaoRepository.findAllByOrderByDataMovimentacaoDesc();
    }

    // Lista o histórico de movimentações de um produto
    @GetMapping("/produto/{produtoId}")
    public List<Movimentacao> listarPorProduto(@PathVariable Long produtoId) {
        return movimentacaoRepository.findByProdutoIdOrderByDataMovimentacaoDesc(produtoId);
    }
}
