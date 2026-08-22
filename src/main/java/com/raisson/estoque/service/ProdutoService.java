package com.raisson.estoque.service;

import com.raisson.estoque.dto.ProdutoRequestDTO;
import com.raisson.estoque.exception.CodigoDuplicadoException;
import com.raisson.estoque.exception.ProdutoNaoEncontradoException;
import com.raisson.estoque.model.Produto;
import com.raisson.estoque.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    @Autowired
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
    }

    public Produto cadastrar(ProdutoRequestDTO dto) {
        if (produtoRepository.existsByCodigo(dto.getCodigo())) {
            throw new CodigoDuplicadoException(dto.getCodigo());
        }

        Produto produto = new Produto();
        produto.setCodigo(dto.getCodigo());
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setCategoria(dto.getCategoria());
        produto.setQuantidade(dto.getQuantidade());
        produto.setEstoqueMinimo(dto.getEstoqueMinimo());
        produto.setPrecoUnitario(dto.getPrecoUnitario());

        return produtoRepository.save(produto);
    }

    public Produto atualizar(Long id, ProdutoRequestDTO dto) {
        Produto produto = buscarPorId(id);

        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setCategoria(dto.getCategoria());
        produto.setEstoqueMinimo(dto.getEstoqueMinimo());
        produto.setPrecoUnitario(dto.getPrecoUnitario());
        // A quantidade (saldo) so e alterada via movimentacao, nunca direto na edicao do cadastro

        return produtoRepository.save(produto);
    }

    public void remover(Long id) {
        Produto produto = buscarPorId(id);
        produtoRepository.delete(produto);
    }

    // Regra de negocio: produtos que ja atingiram o estoque minimo (alerta)
    public List<Produto> listarComEstoqueBaixo() {
        return produtoRepository.findProdutosComEstoqueBaixo();
    }
}
