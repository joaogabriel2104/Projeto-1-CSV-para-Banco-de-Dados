package com.projeto1csv.projeto1csv.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "ataques_ciberneticos")
public class AtaqueCibernetico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fingerprint", length = 64)
    private String fingerprint;

    @Column(name = "event_timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "source_ip_address", nullable = false, length = 15)
    private String sourceIpAddress;

    @Column(name = "destination_ip_address", nullable = false, length = 15)
    private String destinationIpAddress;

    @Column(name = "source_port", nullable = false)
    private Integer sourcePort;

    @Column(name = "destination_port", nullable = false)
    private Integer destinationPort;

    @Column(nullable = false, length = 10)
    private String protocol;

    @Column(name = "packet_length", nullable = false)
    private Integer packetLength;

    @Column(name = "packet_type", nullable = false, length = 20)
    private String packetType;

    @Column(name = "traffic_type", nullable = false, length = 20)
    private String trafficType;

    @Column(name = "payload_data", columnDefinition = "TEXT")
    private String payloadData;

    @Column(name = "malware_indicators", length = 30)
    private String malwareIndicators;

    @Column(name = "anomaly_scores", nullable = false)
    private Double anomalyScores;

    @Column(name = "alerts_warnings", length = 50)
    private String alertsWarnings;

    @Column(name = "attack_type", nullable = false, length = 30)
    private String attackType;

    @Column(name = "attack_signature", nullable = false, length = 50)
    private String attackSignature;

    @Column(name = "action_taken", nullable = false, length = 20)
    private String actionTaken;

    @Column(name = "severity_level", nullable = false, length = 20)
    private String severityLevel;

    @Column(name = "user_information", nullable = false, length = 100)
    private String userInformation;

    @Column(name = "device_information", nullable = false, length = 200)
    private String deviceInformation;

    @Column(name = "network_segment", nullable = false, length = 30)
    private String networkSegment;

    @Column(name = "geo_location_data", nullable = false, length = 100)
    private String geoLocationData;

    @Column(name = "proxy_information", length = 50)
    private String proxyInformation;

    @Column(name = "firewall_logs", length = 50)
    private String firewallLogs;

    @Column(name = "ids_ips_alerts", length = 50)
    private String idsIpsAlerts;

    @Column(name = "log_source", nullable = false, length = 30)
    private String logSource;

    public AtaqueCibernetico() {
    }

    public Long getId() { return id; }
    public String getFingerprint() { return fingerprint; }
    public void setFingerprint(String fingerprint) { this.fingerprint = fingerprint; }

    public AtaqueCibernetico(
            LocalDateTime timestamp,
            String sourceIpAddress,
            String destinationIpAddress,
            Integer sourcePort,
            Integer destinationPort,
            String protocol,
            Integer packetLength,
            String packetType,
            String trafficType,
            String payloadData,
            String malwareIndicators,
            Double anomalyScores,
            String alertsWarnings,
            String attackType,
            String attackSignature,
            String actionTaken,
            String severityLevel,
            String userInformation,
            String deviceInformation,
            String networkSegment,
            String geoLocationData,
            String proxyInformation,
            String firewallLogs,
            String idsIpsAlerts,
            String logSource) {
        this.timestamp = timestamp;
        this.sourceIpAddress = sourceIpAddress;
        this.destinationIpAddress = destinationIpAddress;
        this.sourcePort = sourcePort;
        this.destinationPort = destinationPort;
        this.protocol = protocol;
        this.packetLength = packetLength;
        this.packetType = packetType;
        this.trafficType = trafficType;
        this.payloadData = payloadData;
        this.malwareIndicators = malwareIndicators;
        this.anomalyScores = anomalyScores;
        this.alertsWarnings = alertsWarnings;
        this.attackType = attackType;
        this.attackSignature = attackSignature;
        this.actionTaken = actionTaken;
        this.severityLevel = severityLevel;
        this.userInformation = userInformation;
        this.deviceInformation = deviceInformation;
        this.networkSegment = networkSegment;
        this.geoLocationData = geoLocationData;
        this.proxyInformation = proxyInformation;
        this.firewallLogs = firewallLogs;
        this.idsIpsAlerts = idsIpsAlerts;
        this.logSource = logSource;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getSourceIpAddress() { return sourceIpAddress; }
    public void setSourceIpAddress(String sourceIpAddress) { this.sourceIpAddress = sourceIpAddress; }
    public String getDestinationIpAddress() { return destinationIpAddress; }
    public void setDestinationIpAddress(String destinationIpAddress) { this.destinationIpAddress = destinationIpAddress; }
    public Integer getSourcePort() { return sourcePort; }
    public void setSourcePort(Integer sourcePort) { this.sourcePort = sourcePort; }
    public Integer getDestinationPort() { return destinationPort; }
    public void setDestinationPort(Integer destinationPort) { this.destinationPort = destinationPort; }
    public String getProtocol() { return protocol; }
    public void setProtocol(String protocol) { this.protocol = protocol; }
    public Integer getPacketLength() { return packetLength; }
    public void setPacketLength(Integer packetLength) { this.packetLength = packetLength; }
    public String getPacketType() { return packetType; }
    public void setPacketType(String packetType) { this.packetType = packetType; }
    public String getTrafficType() { return trafficType; }
    public void setTrafficType(String trafficType) { this.trafficType = trafficType; }
    public String getPayloadData() { return payloadData; }
    public void setPayloadData(String payloadData) { this.payloadData = payloadData; }
    public String getMalwareIndicators() { return malwareIndicators; }
    public void setMalwareIndicators(String malwareIndicators) { this.malwareIndicators = malwareIndicators; }
    public Double getAnomalyScores() { return anomalyScores; }
    public void setAnomalyScores(Double anomalyScores) { this.anomalyScores = anomalyScores; }
    public String getAlertsWarnings() { return alertsWarnings; }
    public void setAlertsWarnings(String alertsWarnings) { this.alertsWarnings = alertsWarnings; }
    public String getAttackType() { return attackType; }
    public void setAttackType(String attackType) { this.attackType = attackType; }
    public String getAttackSignature() { return attackSignature; }
    public void setAttackSignature(String attackSignature) { this.attackSignature = attackSignature; }
    public String getActionTaken() { return actionTaken; }
    public void setActionTaken(String actionTaken) { this.actionTaken = actionTaken; }
    public String getSeverityLevel() { return severityLevel; }
    public void setSeverityLevel(String severityLevel) { this.severityLevel = severityLevel; }
    public String getUserInformation() { return userInformation; }
    public void setUserInformation(String userInformation) { this.userInformation = userInformation; }
    public String getDeviceInformation() { return deviceInformation; }
    public void setDeviceInformation(String deviceInformation) { this.deviceInformation = deviceInformation; }
    public String getNetworkSegment() { return networkSegment; }
    public void setNetworkSegment(String networkSegment) { this.networkSegment = networkSegment; }
    public String getGeoLocationData() { return geoLocationData; }
    public void setGeoLocationData(String geoLocationData) { this.geoLocationData = geoLocationData; }
    public String getProxyInformation() { return proxyInformation; }
    public void setProxyInformation(String proxyInformation) { this.proxyInformation = proxyInformation; }
    public String getFirewallLogs() { return firewallLogs; }
    public void setFirewallLogs(String firewallLogs) { this.firewallLogs = firewallLogs; }
    public String getIdsIpsAlerts() { return idsIpsAlerts; }
    public void setIdsIpsAlerts(String idsIpsAlerts) { this.idsIpsAlerts = idsIpsAlerts; }
    public String getLogSource() { return logSource; }
    public void setLogSource(String logSource) { this.logSource = logSource; }
}
