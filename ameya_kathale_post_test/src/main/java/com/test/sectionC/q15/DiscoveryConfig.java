// Q15 - Service Discovery and load-balanced RestTemplate
//
// Why not hardcode IPs:
//   Microservice instances can be restarted, scaled up/down, or moved to different hosts.
//   Eureka tracks all live instances dynamically, so services always find each other
//   by name (e.g. "order-service") instead of a fixed IP that might be stale.
//
// Tool used in class: Netflix Eureka

package com.test.sectionC.q15;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class DiscoveryConfig {

    // @LoadBalanced makes RestTemplate resolve service names via Eureka
    // so you can call http://order-service/... instead of http://192.168.1.5:8081/...
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
