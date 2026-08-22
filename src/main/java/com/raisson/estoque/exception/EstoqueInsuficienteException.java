package com.raisson.estoque.exception;

public class EstoqueInsuficienteException extends RuntimeException {
    public EstoqueInsuficienteException(String nomeProduto, Integer saldoAtual, Integer quantidadeSolicitada) {
        super(String.format(
            "Estoque insuficiente para o produto '%s'. Saldo atual: %d, quantidade solicitada: %d",
            nomeProduto, saldoAtual, quantidadeSolicitada
        ));
    }
}
