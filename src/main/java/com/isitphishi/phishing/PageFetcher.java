package com.isitphishi.phishing;

import java.io.IOException;

import org.jsoup.Jsoup;

public class PageFetcher {

    public static String getHtml(String url) {

        try {

            return Jsoup.connect(url)
                    .get()
                    .html();

        } catch (IOException e) {

            return "";
        }
    }
}