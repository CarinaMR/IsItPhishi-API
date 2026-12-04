package com.isitphishi.phishing;

public class AnalyzeResponse {

    final String riskLevel;
    final int score;
    final String details;

    public AnalyzeResponse(String riskLevel, int score, String details){
        this.riskLevel= riskLevel;
        this.score = score;
        this.details = details;
    }
    
    public String getRiskLevel(){
        return riskLevel;
    }

    public int getScore(){
        return score;
    }

    public String getDetails(){
        return details;
    }
}
