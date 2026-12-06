package com.projeto1csv.projeto1csv.service;

import com.projeto1csv.projeto1csv.model.AtaqueCibernetico;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;

public final class FingerprintAtaque {
    private FingerprintAtaque() {
    }

    public static String gerar(AtaqueCibernetico a) {
        List<String> valores = List.of(
                valor(a.getTimestamp()), valor(a.getSourceIpAddress()), valor(a.getDestinationIpAddress()),
                valor(a.getSourcePort()), valor(a.getDestinationPort()), valor(a.getProtocol()),
                valor(a.getPacketLength()), valor(a.getPacketType()), valor(a.getTrafficType()),
                valor(a.getPayloadData()), valor(a.getMalwareIndicators()), valor(a.getAnomalyScores()),
                valor(a.getAlertsWarnings()), valor(a.getAttackType()), valor(a.getAttackSignature()),
                valor(a.getActionTaken()), valor(a.getSeverityLevel()), valor(a.getUserInformation()),
                valor(a.getDeviceInformation()), valor(a.getNetworkSegment()), valor(a.getGeoLocationData()),
                valor(a.getProxyInformation()), valor(a.getFirewallLogs()), valor(a.getIdsIpsAlerts()),
                valor(a.getLogSource())
        );
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            for (String valor : valores) {
                byte[] bytes = valor.getBytes(StandardCharsets.UTF_8);
                digest.update(ByteBuffer.allocate(Integer.BYTES).putInt(bytes.length).array());
                digest.update(bytes);
            }
            return HexFormat.of().formatHex(digest.digest());
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 indisponível", e);
        }
    }

    private static String valor(Object valor) {
        return valor == null ? "" : valor.toString();
    }
}
