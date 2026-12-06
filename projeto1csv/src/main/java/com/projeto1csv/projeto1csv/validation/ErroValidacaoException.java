package com.projeto1csv.projeto1csv.validation;

import java.util.List;

public class ErroValidacaoException extends RuntimeException {
    private final List<String> erros;

    public ErroValidacaoException(List<String> erros) {
        super(String.join("; ", erros));
        this.erros = List.copyOf(erros);
    }

    public List<String> getErros() {
        return erros;
    }
}
