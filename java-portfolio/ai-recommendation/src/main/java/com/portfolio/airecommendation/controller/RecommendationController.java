package com.portfolio.airecommendation.controller;

import com.portfolio.airecommendation.service.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    private final RecommendationService recommendationService = new RecommendationService();

    @GetMapping
    public ResponseEntity<String> recommend(@RequestParam(defaultValue = "user123") String userId) {
        return ResponseEntity.ok(recommendationService.recommend(userId));
    }
}
