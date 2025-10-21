package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.Random;

@RestController
public class HelloController {

    private final Random random = new Random();

    @GetMapping("/hello")
    public Map<String, Object> hello() throws InterruptedException {
        long sleep = random.nextInt(200);
        Thread.sleep(sleep);
        return Map.of("message", "Hello from Nafiul Islam", "sleepMs", sleep);
    }
}
