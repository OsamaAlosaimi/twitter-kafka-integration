Twitter Kafka Integration

A backend application built with Java, Spring Boot, and Apache Kafka to process tweet data using a Producer–Consumer architecture.

The project demonstrates asynchronous messaging, REST API development, JSON parsing, and integration between independent Spring Boot services.

Architecture

The application consists of two independent services:

* Producer: Exposes a REST API, processes incoming tweet data, and publishes messages to a Kafka topic.
* Kafka: Acts as the message broker, enabling asynchronous communication between services.
* Consumer: Subscribes to the Kafka topic and processes incoming messages.

        HTTP Request
             |
             v
    Producer (Spring Boot)
             |
        JSON Parsing
             |
             v
      Kafka Topic
      tweets-topic
             |
             v
    Consumer (Spring Boot)
             |
             v
      Message Processing

Technologies Used

* Java 17
* Spring Boot
* Apache Kafka
* Apache ZooKeeper
* Maven
* Docker Compose
* REST APIs
* JSON Processing

Project Structure

twitter-kafka-integration/
│
├── producer/
│   ├── src/
│   └── pom.xml
│
├── consumer/
│   ├── src/
│   └── pom.xml
│
├── docker-compose.yml
└── pom.xml

Prerequisites

Make sure you have the following installed:

* JDK 17 or later
* Maven
* Docker Desktop

Getting Started

1. Clone the Repository

git clone https://github.com/Osamamalotaibi/twitter-kafka-integration.git
cd twitter-kafka-integration

2. Start Kafka and ZooKeeper

docker compose up -d

3. Configure Environment Variables

The Producer uses a RapidAPI key for external tweet fetching.

Set your API key as an environment variable:

export RAPIDAPI_KEY="your_api_key"

Make sure the key is configured in application.properties using:

rapidapi.key=${RAPIDAPI_KEY}

Never commit API keys or other sensitive credentials to GitHub.

4. Run the Consumer

Open a terminal:

mvn -pl consumer spring-boot:run

5. Run the Producer

Open another terminal and set the API key if required:

export RAPIDAPI_KEY="your_api_key"
mvn -pl producer spring-boot:run

The Producer runs on port 9090.

API Usage

Process a Tweet

Endpoint:

POST /tweets

Request Body:

{
  "text": "Hello Kafka! This is my first integration test.",
  "createdAt": "2026-12-28T00:40:00"
}

Example using cURL:

curl -X POST http://localhost:9090/tweets \
-H "Content-Type: application/json" \
-d '{"text":"Hello Kafka!","createdAt":"2026-12-28T00:40:00"}'

Response:

Tweets processed!

The Producer processes the tweet and publishes it to the tweets-topic Kafka topic.

The Consumer receives and processes the message asynchronously.

Key Features

* RESTful API for receiving tweet data.
* JSON parsing and mapping to DTO objects.
* Asynchronous communication using Apache Kafka.
* Independent Producer and Consumer services.
* Docker Compose environment for Kafka and ZooKeeper.
* Environment-based configuration for API credentials.

Author

Osama Alosaimi

GitHub