package com.isitphishi.phishing;

public class RiskAssesment {
    private int score;
    private String riskLevel;

    public RiskAssesment(int score, String riskLevel){
        this.score = score;
        this.riskLevel =riskLevel;
    }

    public int getScore(){
        return score;
    }

    public String getRiskLevel(){
        return riskLevel;
    }
}
