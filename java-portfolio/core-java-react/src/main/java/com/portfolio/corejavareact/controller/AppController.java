
package com.portfolio.corejavareact.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/app")
public class AppController {
    @GetMapping("/status")
    public ResponseEntity<String> status() {
        return ResponseEntity.ok("Core Java React backend is running");
    }
}
