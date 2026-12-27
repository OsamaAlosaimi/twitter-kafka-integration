package com.example.twitterapp.service;

import com.example.twitterapp.dto.TweetDto;
import com.example.twitterapp.mapper.TweetMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TweetService {

    private final KafkaService kafkaService;

    public TweetService(KafkaService kafkaService) {
        this.kafkaService = kafkaService;
    }

    public void processTweets(String tweetJson) {
        List<TweetDto> tweets = TweetMapper.mapFromJson(tweetJson);
        for (TweetDto tweet : tweets) {
            String message = "Tweet: " + tweet.getText() + "\nCreated at: " + tweet.getCreatedAt();
            kafkaService.sendMessage("tweets-topic", message);
        }
    }
}