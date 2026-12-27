package com.example.twitterapp.service;

import com.example.twitterapp.dto.TweetDto;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TweetParserService {

    public List<TweetDto> parseTweets(String tweetJson) {
        List<TweetDto> tweets = new ArrayList<>();

        JSONObject json = new JSONObject(tweetJson);
        JSONArray instructions = json
                .getJSONObject("data")
                .getJSONObject("threaded_conversation_with_injections_v2")
                .getJSONArray("instructions");

        for (int i = 0; i < instructions.length(); i++) {
            JSONObject instruction = instructions.getJSONObject(i);

            if (instruction.has("entries")) {
                JSONArray entries = instruction.getJSONArray("entries");

                for (int j = 0; j < entries.length(); j++) {
                    JSONObject entry = entries.getJSONObject(j);

                    if (entry.has("content") && entry.getJSONObject("content").has("itemContent")) {
                        JSONObject itemContent = entry.getJSONObject("content").getJSONObject("itemContent");

                        if (itemContent.has("tweet_results")) {
                            JSONObject legacy = itemContent
                                    .getJSONObject("tweet_results")
                                    .getJSONObject("result")
                                    .getJSONObject("legacy");

                            String text = legacy.getString("full_text");
                            String createdAt = legacy.getString("created_at");

                            tweets.add(new TweetDto(text, createdAt));
                        }
                    }
                }
            }
        }

        return tweets;
    }
}