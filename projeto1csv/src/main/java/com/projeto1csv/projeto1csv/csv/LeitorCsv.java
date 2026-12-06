package com.projeto1csv.projeto1csv.csv;

import com.projeto1csv.projeto1csv.model.AtaqueCibernetico;
import com.projeto1csv.projeto1csv.validation.ValidadorAtaqueCibernetico;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PushbackReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LeitorCsv {
    private final ValidadorAtaqueCibernetico validador = new ValidadorAtaqueCibernetico();

    private static final List<String> CABECALHOS_ESPERADOS = List.of(
            "Timestamp", "Source IP Address", "Destination IP Address", "Source Port",
            "Destination Port", "Protocol", "Packet Length", "Packet Type", "Traffic Type",
            "Payload Data", "Malware Indicators", "Anomaly Scores", "Alerts/Warnings",
            "Attack Type", "Attack Signature", "Action Taken", "Severity Level",
            "User Information", "Device Information", "Network Segment", "Geo-location Data",
            "Proxy Information", "Firewall Logs", "IDS/IPS Alerts", "Log Source"
    );
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public long contarRegistros(Path caminho) throws IOException {
        long quantidade = 0;
        try (BufferedReader bufferedReader = Files.newBufferedReader(caminho, StandardCharsets.UTF_8);
             PushbackReader reader = semBOM(bufferedReader);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .setIgnoreEmptyLines(true)
                     .get()
                     .parse(reader)) {

            if (!parser.getHeaderNames().equals(CABECALHOS_ESPERADOS)) {
                throw new IOException("O cabeçalho do CSV não corresponde às 25 colunas esperadas.");
            }

            for (CSVRecord registro : parser) {
                if (registro.size() != CABECALHOS_ESPERADOS.size()) {
                    throw new IOException("Registro CSV " + registro.getRecordNumber()
                            + " contém " + registro.size() + " colunas; eram esperadas 25.");
                }
                quantidade++;
            }
        }
        return quantidade;
    }

    public ResultadoLeituraCsv lerAtaques(Path caminho) throws IOException {
        List<AtaqueCibernetico> ataques = new ArrayList<>();
        List<ErroRegistroCsv> erros = new ArrayList<>();
        long registrosLidos = 0;
        try (BufferedReader bufferedReader = Files.newBufferedReader(caminho, StandardCharsets.UTF_8);
             PushbackReader reader = semBOM(bufferedReader);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .setIgnoreEmptyLines(true)
                     .get()
                     .parse(reader)) {

            if (!parser.getHeaderNames().equals(CABECALHOS_ESPERADOS)) {
                throw new IOException("O cabeçalho do CSV não corresponde às 25 colunas esperadas.");
            }

            for (CSVRecord registro : parser) {
                registrosLidos++;
                if (registro.size() != CABECALHOS_ESPERADOS.size()) {
                    erros.add(new ErroRegistroCsv(registro.getRecordNumber(),
                            "Esperadas 25 colunas, encontradas " + registro.size()));
                    continue;
                }
                try {
                    AtaqueCibernetico ataque = converter(registro);
                    validador.validar(ataque);
                    ataques.add(ataque);
                } catch (RuntimeException e) {
                    erros.add(new ErroRegistroCsv(registro.getRecordNumber(), e.getMessage()));
                }
            }
        }
        return new ResultadoLeituraCsv(List.copyOf(ataques), List.copyOf(erros), registrosLidos);
    }

    private AtaqueCibernetico converter(CSVRecord registro) {
        return new AtaqueCibernetico(
                LocalDateTime.parse(registro.get(0), FORMATO_DATA),
                texto(registro, 1),
                texto(registro, 2),
                Integer.valueOf(registro.get(3)),
                Integer.valueOf(registro.get(4)),
                texto(registro, 5),
                Integer.valueOf(registro.get(6)),
                texto(registro, 7),
                texto(registro, 8),
                textoOpcional(registro, 9),
                textoOpcional(registro, 10),
                Double.valueOf(registro.get(11)),
                textoOpcional(registro, 12),
                texto(registro, 13),
                texto(registro, 14),
                texto(registro, 15),
                texto(registro, 16),
                texto(registro, 17),
                texto(registro, 18),
                texto(registro, 19),
                texto(registro, 20),
                textoOpcional(registro, 21),
                textoOpcional(registro, 22),
                textoOpcional(registro, 23),
                texto(registro, 24)
        );
    }

    private String texto(CSVRecord registro, int coluna) {
        return registro.get(coluna).trim();
    }

    private String textoOpcional(CSVRecord registro, int coluna) {
        String valor = texto(registro, coluna);
        return valor.isEmpty() ? null : valor;
    }

    private PushbackReader semBOM(BufferedReader reader) throws IOException {
        PushbackReader pushbackReader = new PushbackReader(reader, 1);
        int firstCharacter = pushbackReader.read();
        if (firstCharacter != 0xFEFF && firstCharacter != -1) {
            pushbackReader.unread(firstCharacter);
        }
        return pushbackReader;
    }
}
