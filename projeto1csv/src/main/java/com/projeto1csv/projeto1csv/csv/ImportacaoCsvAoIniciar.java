package com.projeto1csv.projeto1csv.csv;

import com.projeto1csv.projeto1csv.repository.AtaqueRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Component
public class ImportacaoCsvAoIniciar implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(ImportacaoCsvAoIniciar.class);

    @Value("${app.csv.path:../cybersecurity_attacks.csv}")
    private String caminhoCsv;

    private final LeitorCsv leitorCsv;
    private final AtaqueRepository ataqueRepository;

    public ImportacaoCsvAoIniciar(AtaqueRepository ataqueRepository) {
        this.leitorCsv = new LeitorCsv();
        this.ataqueRepository = ataqueRepository;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        var ataques = leitorCsv.lerAtaques(Path.of(caminhoCsv));
        var persistidos = ataqueRepository.saveAll(ataques);
        log.info("Importação concluída: {} de {} ataques persistidos no PostgreSQL", persistidos.size(), ataques.size());
    }
}
