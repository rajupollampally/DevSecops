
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
    private final FraudScoringService service = new FraudScoringService();

    @PostMapping("/score")
    public ResponseEntity<String> score(@RequestBody String payload) {
        return ResponseEntity.ok(service.classify(payload));
    }
}
