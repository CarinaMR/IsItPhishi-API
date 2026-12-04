package com.isitphishi.phishing;

import org.springframework.stereotype.Service;

@Service
public class PhishingService {

    public AnalyzeResponse analyze(String url){
        StringBuilder report = new StringBuilder();

        report.append(PhishingDetector.analyze(url));

        report.append("\n\n");

        report.append(NetworkAnalyzer.analyze(url, url, 0));

        report.append("\n\n");

        //report.append(WebContentAnalyzer.analyze(url,""));
        String html= PageFetcher.getHtml(url);
        report.append(WebContentAnalyzer.analyze(url,html));

        String details = report.toString();

        int score =0;

        if(details.contains("+7"))
            score += 7;
        if(details.contains("+5"))
            score += 5;
        if(details.contains("+3"))
            score += 3;

        String riskLevel;
        
        if(score <10)
            riskLevel = "Low";
        else if(score <20)
            riskLevel = "Medium";
        else
            riskLevel = "High";
        
        return new AnalyzeResponse(riskLevel, score, details);
    }
    
}
