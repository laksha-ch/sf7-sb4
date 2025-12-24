package org.learning.otel.controller;

import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import io.micrometer.observation.annotation.Observed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController {
    private static final Logger log = LoggerFactory.getLogger(LogController.class);

    private final ObservationRegistry observationRegistry;

    public LogController(ObservationRegistry observationRegistry) {
        this.observationRegistry = observationRegistry;
    }

    @GetMapping("/")
    @Observed(name="home.count")
    public String log(){
            log.info("Log GET end point is called");
            return "Hello from Log Controller";
    }

    @GetMapping("/greet/{name}")
    public String greet(@PathVariable String name){
        log.info("Greet message: {}", name);
        simulateWork();
        return "Hello, "+name+"!";
    }

    @GetMapping("/slow")
    public String slow() throws InterruptedException {
        log.info("Started slow operation");
        Thread.sleep(1000);
        log.info("Slow operation completed");
        return "Done!";
    }

    private void simulateWork() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
