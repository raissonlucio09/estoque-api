package com.raisson.estoque.controller;

import com.raisson.estoque.dto.ApiResponse;
import com.raisson.estoque.dto.MovimentacaoRequestDTO;
import com.raisson.estoque.model.Movimentacao;
import com.raisson.estoque.model.Produto;
import com.raisson.estoque.service.MovimentacaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    @Autowired
    public MovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Movimentacao>> registrar(@Valid @RequestBody MovimentacaoRequestDTO dto) {
        Movimentacao movimentacao = movimentacaoService.registrar(dto);

        Produto produto = movimentacao.getProduto();
        String mensagem = "Movimentacao registrada com sucesso";
        if (produto.estoqueAbaixoDoMinimo()) {
            mensagem += ". ALERTA: o produto '" + produto.getNome() + "' esta no estoque minimo ou abaixo dele ("
                    + produto.getQuantidade() + "/" + produto.getEstoqueMinimo() + ")";
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.sucesso(mensagem, movimentacao));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Movimentacao>>> listarTodas() {
        return ResponseEntity.ok(ApiResponse.sucesso("Movimentacoes listadas com sucesso", movimentacaoService.listarTodas()));
    }

    @GetMapping("/produto/{produtoId}")
    public ResponseEntity<ApiResponse<List<Movimentacao>>> listarPorProduto(@PathVariable Long produtoId) {
        return ResponseEntity.ok(ApiResponse.sucesso("Historico do produto", movimentacaoService.listarPorProduto(produtoId)));
    }
}
