package org.YagoSantos.projeto.exception;

public class ErroConexãoBancoDeDados extends RuntimeException {
    public ErroConexãoBancoDeDados(String message) {
        super(message);
    }
}
