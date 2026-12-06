package com.projeto1csv.projeto1csv.validation;

import java.util.ArrayList;
import java.util.List;

public abstract class ValidadorAbstrato<T> implements Validador<T> {
    protected final List<String> erros = new ArrayList<>();

    protected void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            erros.add(mensagem);
        }
    }

    protected void limparErros() {
        erros.clear();
    }

    protected void lancarSeHouverErros() {
        if (!erros.isEmpty()) {
            throw new ErroValidacaoException(erros);
        }
    }
}
