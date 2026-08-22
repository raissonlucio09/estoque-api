package com.raisson.estoque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public class ProdutoRequestDTO {

    @NotBlank(message = "O codigo do produto e obrigatorio")
    private String codigo;

    @NotBlank(message = "O nome do produto e obrigatorio")
    private String nome;

    private String descricao;

    private String categoria;

    @NotNull(message = "A quantidade inicial e obrigatoria")
    @PositiveOrZero(message = "A quantidade nao pode ser negativa")
    private Integer quantidade;

    @NotNull(message = "O estoque minimo e obrigatorio")
    @PositiveOrZero(message = "O estoque minimo nao pode ser negativo")
    private Integer estoqueMinimo;

    @NotNull(message = "O preco unitario e obrigatorio")
    private BigDecimal precoUnitario;

    // getters e setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Integer getEstoqueMinimo() { return estoqueMinimo; }
    public void setEstoqueMinimo(Integer estoqueMinimo) { this.estoqueMinimo = estoqueMinimo; }

    public BigDecimal getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(BigDecimal precoUnitario) { this.precoUnitario = precoUnitario; }
}
