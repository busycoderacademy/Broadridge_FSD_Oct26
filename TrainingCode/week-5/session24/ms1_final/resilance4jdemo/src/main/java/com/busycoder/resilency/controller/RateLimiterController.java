package com.busycoder.resilency.controller;

import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@RestController
public class RateLimiterController {
    @GetMapping("bankdemo")
    @RateLimiter(name = "helloControllerLimiter", fallbackMethod = "helloFallback")
    public String helloController(){
        return  "hello controller "+ LocalDateTime.now().toString();
    }
    public String helloFallback(RequestNotPermitted ex) {
        throw new ResponseStatusException( HttpStatus.TOO_MANY_REQUESTS, "Too many requests. Try again later.");
    }
}
