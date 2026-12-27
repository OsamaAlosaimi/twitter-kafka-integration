package com.example.twitterconsumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "tweets-topic", groupId = "tweet-group")
    public void consume(String message) {
        System.out.println(" Received from Kafka: " + message);
    }
}