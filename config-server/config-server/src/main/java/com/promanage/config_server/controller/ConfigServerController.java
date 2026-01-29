package com.promanage.config_server.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigServerController {

    @GetMapping("/test")
    public String test() {
        return "Config Server is running";
    }
}
