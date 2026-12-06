package com.projeto1csv.projeto1csv.csv;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Component
public class ContagemCsvAoIniciar implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(ContagemCsvAoIniciar.class);

    @Value("${app.csv.path:../cybersecurity_attacks.csv}")
    private String caminhoCsv;

    private final LeitorCsv leitorCsv;

    public ContagemCsvAoIniciar() {
        this.leitorCsv = new LeitorCsv();
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        long quantidade = leitorCsv.contarRegistros(Path.of(caminhoCsv));
        log.info("CSV lido com sucesso: {} registros de dados em {}", quantidade, Path.of(caminhoCsv).toAbsolutePath());
    }
}
