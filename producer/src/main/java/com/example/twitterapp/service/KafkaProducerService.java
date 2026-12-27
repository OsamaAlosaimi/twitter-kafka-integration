package com.example.twitterapp.service;

import com.example.twitterapp.dto.TweetDto;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KafkaProducerService {

    @Autowired
    private TweetParserService parserService;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendTweet(String tweetJson) {
        List<TweetDto> tweets = parserService.parseTweets(tweetJson);

        for (TweetDto tweet : tweets) {
            String message = "Tweet: " + tweet.getText() + "\nCreated at: " + tweet.getCreatedAt();
            kafkaTemplate.send("tweets-topic", message);
            System.out.println("Sent to Kafka: " + message);
        }
    }}