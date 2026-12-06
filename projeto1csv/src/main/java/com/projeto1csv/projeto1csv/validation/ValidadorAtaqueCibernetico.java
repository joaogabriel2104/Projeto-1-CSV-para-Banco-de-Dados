package com.projeto1csv.projeto1csv.validation;

import com.projeto1csv.projeto1csv.model.AtaqueCibernetico;

public class ValidadorAtaqueCibernetico extends ValidadorAbstrato<AtaqueCibernetico> {
    @Override
    public void validar(AtaqueCibernetico ataque) {
        limparErros();
        exigir(ataque != null, "O ataque não pode ser nulo");
        if (ataque == null) {
            lancarSeHouverErros();
        }

        exigir(ataque.getTimestamp() != null, "Timestamp é obrigatório");
        exigir(textoPresente(ataque.getSourceIpAddress()), "Source IP Address é obrigatório");
        exigir(textoPresente(ataque.getDestinationIpAddress()), "Destination IP Address é obrigatório");
        exigir(portaValida(ataque.getSourcePort()), "Source Port deve estar entre 0 e 65535");
        exigir(portaValida(ataque.getDestinationPort()), "Destination Port deve estar entre 0 e 65535");
        exigir(textoPresente(ataque.getProtocol()), "Protocol é obrigatório");
        exigir(ataque.getPacketLength() != null && ataque.getPacketLength() >= 0,
                "Packet Length deve ser maior ou igual a zero");
        exigir(textoPresente(ataque.getPacketType()), "Packet Type é obrigatório");
        exigir(textoPresente(ataque.getTrafficType()), "Traffic Type é obrigatório");
        exigir(ataque.getAnomalyScores() != null && Double.isFinite(ataque.getAnomalyScores())
                        && ataque.getAnomalyScores() >= 0 && ataque.getAnomalyScores() <= 100,
                "Anomaly Scores deve estar entre 0 e 100");
        exigir(textoPresente(ataque.getAttackType()), "Attack Type é obrigatório");
        exigir(textoPresente(ataque.getAttackSignature()), "Attack Signature é obrigatório");
        exigir(textoPresente(ataque.getActionTaken()), "Action Taken é obrigatório");
        exigir(textoPresente(ataque.getSeverityLevel()), "Severity Level é obrigatório");
        exigir(textoPresente(ataque.getLogSource()), "Log Source é obrigatório");
        lancarSeHouverErros();
    }

    private boolean portaValida(Integer porta) {
        return porta != null && porta >= 0 && porta <= 65535;
    }

    private boolean textoPresente(String texto) {
        return texto != null && !texto.isBlank();
    }
}
