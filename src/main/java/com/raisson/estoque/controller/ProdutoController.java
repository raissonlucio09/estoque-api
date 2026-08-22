package com.raisson.estoque.controller;

import com.raisson.estoque.dto.ApiResponse;
import com.raisson.estoque.dto.ProdutoRequestDTO;
import com.raisson.estoque.model.Produto;
import com.raisson.estoque.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    @Autowired
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Produto>>> listarTodos() {
        return ResponseEntity.ok(ApiResponse.sucesso("Produtos listados com sucesso", produtoService.listarTodos()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Produto>> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.sucesso("Produto encontrado", produtoService.buscarPorId(id)));
    }

    @GetMapping("/estoque-baixo")
    public ResponseEntity<ApiResponse<List<Produto>>> listarComEstoqueBaixo() {
        List<Produto> produtos = produtoService.listarComEstoqueBaixo();
        String mensagem = produtos.isEmpty()
                ? "Nenhum produto abaixo do estoque minimo"
                : produtos.size() + " produto(s) com estoque no minimo ou abaixo dele";
        return ResponseEntity.ok(ApiResponse.sucesso(mensagem, produtos));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Produto>> cadastrar(@Valid @RequestBody ProdutoRequestDTO dto) {
        Produto produto = produtoService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.sucesso("Produto cadastrado com sucesso", produto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Produto>> atualizar(@PathVariable Long id, @Valid @RequestBody ProdutoRequestDTO dto) {
        return ResponseEntity.ok(ApiResponse.sucesso("Produto atualizado com sucesso", produtoService.atualizar(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> remover(@PathVariable Long id) {
        produtoService.remover(id);
        return ResponseEntity.ok(ApiResponse.sucesso("Produto removido com sucesso", null));
    }
}
