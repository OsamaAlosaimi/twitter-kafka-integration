# Twitter Kafka Integration

A Java and Spring Boot project that sends tweet data through Apache Kafka using two independent services: a producer and a consumer.

## Architecture

```text
HTTP Request
     |
     v
Producer (Spring Boot, port 9090)
     |
     v
Kafka topic: tweets-topic
     |
     v
Consumer (Spring Boot, port 8082)
     |
     v
Console log
```

## Tech Stack

- Java 17
- Spring Boot (producer 3.2.0, consumer 4.0.0)
- Apache Kafka and ZooKeeper (Confluent 7.5.0)
- Maven
- Docker Compose

## Project Structure

```text
twitter-kafka-integration/
├── producer/
├── consumer/
├── docker-compose.yml
└── pom.xml
```

## Prerequisites

- JDK 17 or later
- Maven
- Docker Desktop

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/Osamamalotaibi/twitter-kafka-integration.git
cd twitter-kafka-integration
```

### 2. Start Kafka and ZooKeeper

```bash
docker compose up -d
```

### 3. Run the consumer

```bash
mvn -pl consumer spring-boot:run
```

### 4. Run the producer

Open a second terminal. The API key is only needed to fetch a tweet by ID.

macOS / Linux:

```bash
export RAPIDAPI_KEY="your_api_key"
mvn -pl producer spring-boot:run
```

Windows (PowerShell):

```powershell
$env:RAPIDAPI_KEY="your_api_key"
mvn -pl producer spring-boot:run
```

## API Usage

`POST http://localhost:9090/tweets`

### Send a tweet directly

```bash
curl -X POST http://localhost:9090/tweets \
  -H "Content-Type: application/json" \
  -d '{"text":"Hello Kafka!","createdAt":"2026-12-28T00:40:00"}'
```

### Fetch a tweet by ID

Replace `TWEET_ID` with a real tweet ID.

```bash
curl -X POST http://localhost:9090/tweets \
  -H "Content-Type: application/json" \
  -d '{"tweetId":"TWEET_ID"}'
```

The endpoint also accepts a raw Twitter/X conversation response (JSON with a `data` object).

### Response

```text
Tweets processed!
```

### Consumer output

```text
 Received from Kafka: Tweet: Hello Kafka!
Created at: 2026-12-28T00:40:00
```

## Stop the Services

Press `Ctrl+C` in each application terminal, then run:

```bash
docker compose down
```

## Author

Osama Alosaimi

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
