package com.projeto1csv.projeto1csv.csv;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class LeitorCsvTest {
    @TempDir Path pasta;
    private final LeitorCsv leitor = new LeitorCsv();
    private static final String CABECALHO = "Timestamp,Source IP Address,Destination IP Address,Source Port,Destination Port,Protocol,Packet Length,Packet Type,Traffic Type,Payload Data,Malware Indicators,Anomaly Scores,Alerts/Warnings,Attack Type,Attack Signature,Action Taken,Severity Level,User Information,Device Information,Network Segment,Geo-location Data,Proxy Information,Firewall Logs,IDS/IPS Alerts,Log Source\n";
    private static final String REGISTRO = "2023-05-30 06:33:58,103.216.15.12,84.9.164.252,31225,17616,ICMP,503,Data,HTTP,\"payload linha 1\npayload linha 2\",,28.67,,Malware,Known Pattern B,Logged,Low,Reyansh Dugal,Agent,Segment A,City, ,,,Server\n";

    @Test
    void contaRegistroComQuebraDeLinhaDentroDeCampo() throws Exception {
        Path csv = escrever(CABECALHO + REGISTRO);
        assertEquals(1, leitor.contarRegistros(csv));
    }

    @Test
    void converteRegistroERepresentaCamposOpcionaisVaziosComoNull() throws Exception {
        var resultado = leitor.lerAtaques(escrever(CABECALHO + REGISTRO));
        assertEquals(1, resultado.registrosLidos());
        assertTrue(resultado.erros().isEmpty());
        assertEquals(1, resultado.ataques().size());
        assertEquals("ICMP", resultado.ataques().getFirst().getProtocol());
        assertEquals("payload linha 1\npayload linha 2", resultado.ataques().getFirst().getPayloadData());
        assertNull(resultado.ataques().getFirst().getMalwareIndicators());
    }

    @Test
    void registraErroDaLinhaEContinuaComOsRegistrosValidos() throws Exception {
        String invalido = REGISTRO.replace(",31225,", ",70000,");
        var resultado = leitor.lerAtaques(escrever(CABECALHO + invalido + REGISTRO));
        assertEquals(2, resultado.registrosLidos());
        assertEquals(1, resultado.erros().size());
        assertEquals(1, resultado.ataques().size());
        assertTrue(resultado.erros().getFirst().motivo().contains("Source Port"));
    }

    private Path escrever(String conteudo) throws Exception {
        Path arquivo = pasta.resolve("ataques.csv");
        Files.writeString(arquivo, conteudo);
        return arquivo;
    }
}
