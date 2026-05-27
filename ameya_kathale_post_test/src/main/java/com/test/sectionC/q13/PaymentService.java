// Q13 - Circuit Breaker with Resilience4j
//
// Why needed: if payment-service is down, without a circuit breaker every request still
// tries to call it, causing timeouts that stack up and can crash this service too.
// The circuit breaker "opens" after repeated failures and immediately returns the
// fallback response instead of waiting — keeps the system healthy.

package com.test.sectionC.q13;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentService {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "paymentService", fallbackMethod = "fallback")
    public PaymentResponse makePayment() {
        return restTemplate.getForObject("http://payment-service/pay", PaymentResponse.class);
    }

    // Called automatically when the circuit breaker trips
    public PaymentResponse fallback(Exception e) {
        PaymentResponse response = new PaymentResponse();
        response.setStatus("Payment Service Unavailable. Try again later.");
        return response;
    }
}
