
package org.example.riderservicediscovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class RiderServiceDiscoveryApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                RiderServiceDiscoveryApplication.class, args
        );
    }
}
