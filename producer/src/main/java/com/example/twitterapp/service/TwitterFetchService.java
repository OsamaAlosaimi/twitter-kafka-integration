package com.example.twitterapp.service;

import org.springframework.stereotype.Service;
import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.Dsl;

import java.util.concurrent.CompletableFuture;

@Service
public class TwitterFetchService {

    private final String RAPIDAPI_KEY = "7d5bd010b2msh45ab992346ea8c4p178e3djsn0b333010c1ed";
    private final String RAPIDAPI_HOST = "twitter241.p.rapidapi.com";

    public String fetchTweetById(String tweetId) {
        AsyncHttpClient client = Dsl.asyncHttpClient();

        try {
            CompletableFuture<String> future = client.prepare("GET", "https://" + RAPIDAPI_HOST + "/tweet")
                    .addQueryParam("pid", tweetId)
                    .addHeader("x-rapidapi-key", RAPIDAPI_KEY)
                    .addHeader("x-rapidapi-host", RAPIDAPI_HOST)
                    .execute()
                    .toCompletableFuture()
                    .thenApply(response -> response.getResponseBody());

            return future.join();
        } finally {
            try {
                client.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}