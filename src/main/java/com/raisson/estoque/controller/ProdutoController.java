package com.raisson.estoque.controller;

import com.raisson.estoque.model.Produto;
import com.raisson.estoque.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Controller dos produtos: é aqui que ficam os endereços (endpoints) da API.
// Ex.: GET http://localhost:8080/api/produtos lista todos os produtos.
@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    // Lista todos os produtos cadastrados
    @GetMapping
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    // Busca um produto pelo id
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto nao encontrado"));
    }

    // Lista os produtos que estão no estoque mínimo ou abaixo dele
    @GetMapping("/estoque-baixo")
    public List<Produto> listarComEstoqueBaixo() {
        return produtoRepository.findProdutosComEstoqueBaixo();
    }

    // Cadastra um produto novo
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produto cadastrar(@RequestBody Produto produto) {
        if (produtoRepository.existsByCodigo(produto.getCodigo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ja existe um produto com esse codigo");
        }
        return produtoRepository.save(produto);
    }

    // Atualiza os dados de um produto (a quantidade só muda pelas movimentações)
    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto dadosNovos) {
        Produto produto = buscarPorId(id);

        produto.setNome(dadosNovos.getNome());
        produto.setDescricao(dadosNovos.getDescricao());
        produto.setCategoria(dadosNovos.getCategoria());
        produto.setEstoqueMinimo(dadosNovos.getEstoqueMinimo());
        produto.setPrecoUnitario(dadosNovos.getPrecoUnitario());

        return produtoRepository.save(produto);
    }

    // Exclui um produto
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        produtoRepository.delete(buscarPorId(id));
    }
}
