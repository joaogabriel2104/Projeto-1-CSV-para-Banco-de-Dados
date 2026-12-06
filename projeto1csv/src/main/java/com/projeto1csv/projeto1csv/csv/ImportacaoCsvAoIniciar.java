package com.projeto1csv.projeto1csv.csv;

import com.projeto1csv.projeto1csv.model.AtaqueCibernetico;
import com.projeto1csv.projeto1csv.repository.AtaqueRepository;
import com.projeto1csv.projeto1csv.service.FingerprintAtaque;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

@Component
public class ImportacaoCsvAoIniciar implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(ImportacaoCsvAoIniciar.class);

    @Value("${app.csv.path:../cybersecurity_attacks.csv}")
    private String caminhoCsv;

    @Value("${app.csv.error-report:relatorio-erros-importacao.csv}")
    private String caminhoRelatorio;

    private final LeitorCsv leitorCsv;
    private final AtaqueRepository ataqueRepository;

    public ImportacaoCsvAoIniciar(AtaqueRepository ataqueRepository) {
        this.leitorCsv = new LeitorCsv();
        this.ataqueRepository = ataqueRepository;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        ResultadoLeituraCsv resultado = leitorCsv.lerAtaques(Path.of(caminhoCsv));
        gravarRelatorio(resultado.erros());
        preencherFingerprintsExistentes();
        Set<String> fingerprints = new HashSet<>(ataqueRepository.findFingerprints());
        var novosAtaques = new ArrayList<AtaqueCibernetico>();
        for (var ataque : resultado.ataques()) {
            String fingerprint = FingerprintAtaque.gerar(ataque);
            ataque.setFingerprint(fingerprint);
            if (fingerprints.add(fingerprint)) {
                novosAtaques.add(ataque);
            }
        }
        var persistidos = ataqueRepository.saveAll(novosAtaques);
        long duplicados = resultado.ataques().size() - novosAtaques.size();
        log.info("Importação concluída: lidos={}, válidos={}, persistidos={}, duplicados={}, erros={}",
                resultado.registrosLidos(), resultado.ataques().size(), persistidos.size(), duplicados,
                resultado.erros().size());
        if (!resultado.erros().isEmpty()) {
            log.warn("Relatório de erros gravado em {}", Path.of(caminhoRelatorio).toAbsolutePath());
        }
    }

    private void preencherFingerprintsExistentes() {
        var antigos = ataqueRepository.findAllByFingerprintIsNull();
        if (antigos.isEmpty()) {
            return;
        }
        antigos.forEach(ataque -> ataque.setFingerprint(FingerprintAtaque.gerar(ataque)));
        ataqueRepository.saveAll(antigos);
        log.info("Impressões digitais adicionadas a {} registros já existentes", antigos.size());
    }

    private void gravarRelatorio(java.util.List<ErroRegistroCsv> erros) throws IOException {
        Path destino = Path.of(caminhoRelatorio);
        if (destino.getParent() != null) {
            Files.createDirectories(destino.getParent());
        }
        try (BufferedWriter writer = Files.newBufferedWriter(destino, StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
             CSVPrinter csv = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
            csv.printRecord("linha", "motivo");
            for (ErroRegistroCsv erro : erros) {
                csv.printRecord(erro.linha(), erro.motivo());
            }
        }
    }
}
