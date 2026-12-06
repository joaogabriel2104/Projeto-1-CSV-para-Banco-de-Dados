package com.projeto1csv.projeto1csv.csv;

import com.projeto1csv.projeto1csv.model.AtaqueCibernetico;
import java.util.List;

public record ResultadoLeituraCsv(
        List<AtaqueCibernetico> ataques,
        List<ErroRegistroCsv> erros,
        long registrosLidos) {
}
