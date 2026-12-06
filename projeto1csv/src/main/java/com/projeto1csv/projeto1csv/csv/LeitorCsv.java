package com.projeto1csv.projeto1csv.csv;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PushbackReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LeitorCsv {

    private static final List<String> CABECALHOS_ESPERADOS = List.of(
            "Timestamp", "Source IP Address", "Destination IP Address", "Source Port",
            "Destination Port", "Protocol", "Packet Length", "Packet Type", "Traffic Type",
            "Payload Data", "Malware Indicators", "Anomaly Scores", "Alerts/Warnings",
            "Attack Type", "Attack Signature", "Action Taken", "Severity Level",
            "User Information", "Device Information", "Network Segment", "Geo-location Data",
            "Proxy Information", "Firewall Logs", "IDS/IPS Alerts", "Log Source"
    );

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

    private PushbackReader semBOM(BufferedReader reader) throws IOException {
        PushbackReader pushbackReader = new PushbackReader(reader, 1);
        int firstCharacter = pushbackReader.read();
        if (firstCharacter != 0xFEFF && firstCharacter != -1) {
            pushbackReader.unread(firstCharacter);
        }
        return pushbackReader;
    }
}
