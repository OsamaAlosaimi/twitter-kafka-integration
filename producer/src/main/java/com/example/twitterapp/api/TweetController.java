package com.example.twitterapp.api;

import com.example.twitterapp.service.TweetService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TweetController {

    private final TweetService tweetService;

    public TweetController(TweetService tweetService) {
        this.tweetService = tweetService;
    }

    @PostMapping("/tweets")
    public String sendTweet(@RequestBody String tweetJson) {
        tweetService.processTweets(tweetJson);
        return "Tweets processed!";
    }
}