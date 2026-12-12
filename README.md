# Ride Booking - Service Discovery Server

A **Netflix Eureka Discovery Server** built using Spring Boot and Spring Cloud Netflix Eureka. This service acts as the central service registry for the Ride Booking Microservices architecture.

It enables microservices to dynamically register themselves, discover other services, and communicate without hardcoding hostnames and port numbers.

## Architecture

```text
                 Eureka Discovery Server
                       Port: 8761
                            |
          +-----------------+-----------------+
          |                 |                 |
     Auth Service      User Service      Driver Service
          |                 |                 |
          +-----------------+-----------------+
                            |
                     Booking Service
                            |
                     Location Service
                            |
                    WebSocket Service
```

## Tech Stack

- Java
- Spring Boot
- Spring Cloud Netflix Eureka Server
- Gradle
- Spring Cloud

## Features

- Centralized service registry.
- Automatic microservice registration.
- Dynamic service discovery.
- Health monitoring through Eureka heartbeats.
- Supports multiple instances of the same microservice.
- Reduces hardcoded service URLs.
- Enables service-to-service communication through service discovery.

## Project Configuration

### 1. Add Dependencies

Add the following dependencies to `build.gradle`:

```gradle
dependencies {
    implementation 'org.springframework.cloud:spring-cloud-starter-netflix-eureka-server'
    implementation 'org.springframework.boot:spring-boot-starter-webmvc'
}
```

Configure the Spring Cloud BOM compatible with your Spring Boot version.

### 2. Enable Eureka Server

Add `@EnableEurekaServer` to your main application class:

```java
@SpringBootApplication
@EnableEurekaServer
public class RiderServiceDiscoveryApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            RiderServiceDiscoveryApplication.class,
            args
        );
    }
}
```

### 3. Configure application.properties

```properties
spring.application.name=RiderServiceDiscovery

server.port=8761

eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false

eureka.server.enable-self-preservation=true
```

## Run the Application

```bash
./gradlew bootRun
```

Access the Eureka Dashboard:

http://localhost:8761

## Register a Microservice

Add the Eureka Client dependency to the microservice:

```gradle
implementation 'org.springframework.cloud:spring-cloud-starter-netflix-eureka-client'
```

Configure its `application.properties`:

```properties
spring.application.name=AuthService

server.port=8085

eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
```

Start the microservice. It should automatically register itself with the Eureka Server.

## How Service Discovery Works

1. Eureka Server starts and exposes the service registry.
2. Microservices register their application names and instance information.
3. Eureka clients periodically send heartbeats.
4. Other services discover registered instances using service names.
5. Spring Cloud LoadBalancer can distribute requests across multiple instances.

## Eureka Dashboard

The dashboard displays registered application names, instance IDs, and their availability status.

## Related Microservices

This Discovery Server is designed to work with:

- Auth Service
- User / Passenger Service
- Driver Service
- Booking Service
- Location Service
- WebSocket Service
- API Gateway

## Future Enhancements

- High-availability Eureka Server cluster.
- API Gateway integration.
- Client-side load balancing.
- Graceful service shutdown and deregistration.
- Docker-based deployment.
- Production health monitoring.

---

**Purpose:** Centralized service discovery for the Ride Booking Microservices ecosystem.
