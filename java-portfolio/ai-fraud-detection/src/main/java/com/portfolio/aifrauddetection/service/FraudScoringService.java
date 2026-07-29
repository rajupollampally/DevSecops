
package com.portfolio.aifrauddetection.service;

public class FraudScoringService {
    public String classify(String transaction) {
        return transaction.contains("suspicious") ? "HIGH_RISK" : "LOW_RISK";
    }
}
