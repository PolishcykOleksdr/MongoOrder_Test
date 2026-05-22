package com.test.task.springbootprct.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * author: user,
 * date: 22.05.2026
 */

@RestController
public class PingController {
    @GetMapping("/ping")
    @ResponseStatus(code = HttpStatus.OK)
    public String ping() {
        return "ping";
    }
}