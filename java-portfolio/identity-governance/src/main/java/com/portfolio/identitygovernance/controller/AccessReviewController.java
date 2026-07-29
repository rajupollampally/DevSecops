package com.portfolio.identitygovernance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/access")
public class AccessReviewController {
    @GetMapping("/review")
    public ResponseEntity<String> reviewStatus() {
        return ResponseEntity.ok("Access review workflow ready");
    }
}
