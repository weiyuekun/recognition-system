package com.gxuwz.recognition.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.gxuwz.recognition.entity.User;

/**
 * 首页控制器：登录成功后进入，展示当前登录用户信息。
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String index(HttpSession session, Model model) {
        User user = (User) session.getAttribute(LoginController.SESSION_USER);
        model.addAttribute("user", user);
        return "index";
    }
}
