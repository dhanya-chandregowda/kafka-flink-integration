# Kafka-Flink-SpringBoot Integration Project

A real-time event streaming pipeline built using **Spring Boot**, **Apache Kafka**, and **Apache Flink**.  
This project demonstrates how to produce events, process them via Flink streaming jobs, and consume processed results—all in a fault-tolerant, scalable way.

---

## Overview

This project showcases:

- Producing user event JSON messages to Kafka topic `user-events`
- Processing/enriching these events in real-time using Apache Flink
- Writing processed events back to Kafka topic `user-events-processed-by-flink`
- Consuming and handling processed events in Spring Boot Kafka Consumer
- Managing event offsets and checkpointing for reliability
- Handling JSON serialization/deserialization using Spring Kafka’s serializers

## Technologies Used
- Java 17
- Spring Boot 3.x
- Apache Kafka 3.x
- Apache Flink 1.17.x
- Spring Kafka
- Gradle
- Jackson JSON processor

---

## Architecture

```plaintext
+--------------------+       +-----------------+        +-----------------------+
| Spring Boot        |       | Apache Flink    |        | Spring Boot           |
| Kafka Producer     | ----> | Kafka Source -> | -----> | Kafka Consumer        |
| (user-events)      |       | Flink Job       |        | (user-events-processed)|
+--------------------+       +-----------------+        +-----------------------+

## Setup Instructions
1. **Clone the Repository**:
2. **Start Kafka**: Ensure Kafka is running locally or update `application.yml` with your Kafka broker details.
3. **Start Flink**: Ensure Flink cluster is running locally or update the Flink job configuration.
4. **Run the Application**: Use your IDE or run `./gradlew bootRun` to start the Spring Boot application.
5. **Produce Events**: Use REST endpoint `/events` to produce user events.
6. **Monitor Processing**: Check logs to see Flink processing and Kafka consumption.
7. **Consume Processed Events**: Use REST endpoint `/events/processed` to view processed events.    
8. **Stop the Application**: Use your IDE or `Ctrl+C` in terminal to stop the application.
 Use the command to bring up Kafka and Zookeeper using Docker Compose:
   docker-compose up -d
 Or start Kafka and Zookeeper manually if you have Kafka installed locally.
C:\kafka\kafka> .\bin\windows\zookeeper-server-start.bat .\config\zookeeper.properties
C:\kafka\kafka> .\bin\windows\kafka-server-start.bat .\config\server.properties
 Send event to kafka topic user-events using REST endpoint 
 For Eg end point: http://localhost:8080/send
{
    "userId": "dhanyag",
    "action": "write to kafka",
    "timestamp": "2025-04-28T12:45:32.123Z"
}
