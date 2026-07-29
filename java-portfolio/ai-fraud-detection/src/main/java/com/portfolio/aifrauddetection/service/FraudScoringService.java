package com.portfolio.aifrauddetection.service;

public class FraudScoringService {
    public boolean isHighRisk(String transactionPayload) {
        return transactionPayload.contains("suspicious");
    }
}
