
package com.example.twitterapp.mapper;

import com.example.twitterapp.dto.TweetDto;
import com.example.twitterapp.service.TwitterFetchService;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class TweetMapper {

    private static final TwitterFetchService twitterFetchService =
            new TwitterFetchService();

    public static List<TweetDto> mapFromJson(String tweetJson) {
        List<TweetDto> tweets = new ArrayList<>();
        JSONObject json = new JSONObject(tweetJson);

        // Direct test format
        if (json.has("text") && json.has("createdAt")) {
            tweets.add(new TweetDto(
                    json.getString("text"),
                    json.getString("createdAt")
            ));
            return tweets;
        }

        // Original Twitter/X response format
        if (json.has("data")) {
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

                        if (entry.has("content")
                                && entry.getJSONObject("content").has("itemContent")) {

                            JSONObject itemContent = entry
                                    .getJSONObject("content")
                                    .getJSONObject("itemContent");

                            if (itemContent.has("tweet_results")) {
                                JSONObject tweetResult = itemContent
                                        .getJSONObject("tweet_results")
                                        .getJSONObject("result")
                                        .getJSONObject("legacy");

                                String text = tweetResult.getString("full_text");
                                String createdAt = tweetResult.getString("created_at");

                                tweets.add(new TweetDto(text, createdAt));
                            }
                        }
                    }
                }
            }

        } else if (json.has("tweetId")) {
            String tweetId = json.getString("tweetId");
            String fetchedJson = twitterFetchService.fetchTweetById(tweetId);

            tweets.addAll(mapFromJson(fetchedJson));

        } else {
            System.out.println("Unknown JSON format: " + json);
        }

        return tweets;
    }
}
