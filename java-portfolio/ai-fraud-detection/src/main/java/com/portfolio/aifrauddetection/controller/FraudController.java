package com.portfolio.aifrauddetection.controller;

import com.portfolio.aifrauddetection.service.FraudScoringService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fraud")
public class FraudController {
    private final FraudScoringService scoringService = new FraudScoringService();

    @PostMapping("/score")
    public ResponseEntity<String> scoreTransaction(@RequestBody String transaction) {
        boolean highRisk = scoringService.isHighRisk(transaction);
        return ResponseEntity.ok(highRisk ? "HIGH_RISK" : "LOW_RISK");
    }
}
