package com.isitphishi.phishing;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")

public class AnalyzeController {

    private final PhishingService service;

    public AnalyzeController(PhishingService service) {
        this.service = service;

        System.out.println("Analyze Controller Loaded");
    }

    @GetMapping("/test")
    public String test() {
        return "Backend is running!";
    }

    @PostMapping("/analyze")
    public AnalyzeResponse analyze(@RequestBody AnalyzeRequest request) {
        
        
        return service.analyze(request.getUrl());
    }
    
}