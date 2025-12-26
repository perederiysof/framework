package ru.vsu.web2.controller;

import jakarta.annotation.PostConstruct;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Order(1)
public class RootRedirectController {
    @GetMapping(value = "/", produces = "text/html")
    public String root() {
        return "redirect:/swagger-ui/index.html";
    }
}
