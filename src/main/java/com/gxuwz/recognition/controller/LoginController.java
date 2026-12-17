package com.gxuwz.recognition.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gxuwz.recognition.entity.User;
import com.gxuwz.recognition.service.UserService;

/**
 * 登录控制器：试卷功能需求（1）用户登录。
 */
@Controller
public class LoginController {

    /** 会话中保存登录用户的键名，拦截器也读取它 */
    public static final String SESSION_USER = "LOGIN_USER";

    private final UserService userService;

    @Autowired
    public LoginController(UserService userService) {
        this.userService = userService;
    }

    /** 展示登录页；已登录则直接进首页 */
    @GetMapping("/login")
    public String loginPage(HttpSession session, Model model) {
        Object current = session.getAttribute(SESSION_USER);
        if (current != null) {
            return "redirect:/";
        }
        model.addAttribute("account", "");
        return "login";
    }

    /** 处理登录表单 */
    @PostMapping("/login")
    public String doLogin(@RequestParam(value = "account", required = false) String account,
                          @RequestParam(value = "password", required = false) String password,
                          HttpSession session, Model model) {

        model.addAttribute("account", account == null ? "" : account);

        if (account == null || account.trim().isEmpty()
                || password == null || password.isEmpty()) {
            model.addAttribute("error", "请输入账号和密码");
            return "login";
        }

        User user = userService.login(account, password);
        if (user == null) {
            model.addAttribute("error", "账号或密码错误，或该账号已被停用");
            return "login";
        }

        session.setAttribute(SESSION_USER, user);
        return "redirect:/";
    }

    /** 退出登录 */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
