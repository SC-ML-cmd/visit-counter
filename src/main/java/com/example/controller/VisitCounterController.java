package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VisitCounterController {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @GetMapping("/visit")
    public String visit() {
        Long count = redisTemplate.opsForValue().increment("visit_count");
        return "Total visits: " + count;
    }

    @GetMapping("/count")
    public String count() {
        String count = redisTemplate.opsForValue().get("visit_count");
        if (count == null) {
            count = "0";
        }
        return "Current visit count: " + count;
    }
}