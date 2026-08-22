package com.raisson.estoque.exception;

public class CodigoDuplicadoException extends RuntimeException {
    public CodigoDuplicadoException(String codigo) {
        super("Ja existe um produto cadastrado com o codigo: " + codigo);
    }
}
