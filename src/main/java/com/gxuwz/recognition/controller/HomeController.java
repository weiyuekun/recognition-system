package com.gxuwz.recognition.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页控制器：仅用于验证 Spring MVC + Thymeleaf 链路是否通畅。。
 * 
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index";
    }
}

