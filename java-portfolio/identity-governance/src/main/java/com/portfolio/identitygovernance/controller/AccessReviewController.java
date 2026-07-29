
package com.portfolio.identitygovernance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/access")
public class AccessReviewController {
    @GetMapping("/review")
    public ResponseEntity<String> review() {
        return ResponseEntity.ok("Identity governance review ready");
    }
}
