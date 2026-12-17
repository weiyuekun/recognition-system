package com.gxuwz.recognition.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.gxuwz.recognition.controller.LoginController;
import com.gxuwz.recognition.entity.User;

/**
 * 登录拦截器：未登录访问任何业务页面都会被重定向到登录页。
 * 同时做最基础的角色校验：/admin 开头的地址只允许系统管理员访问。
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        HttpSession session = request.getSession(false);
        Object attr = (session == null) ? null : session.getAttribute(LoginController.SESSION_USER);

        if (attr == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }

        // 角色校验：系统管理员专属地址
        String uri = request.getRequestURI();
        String ctx = request.getContextPath();
        if (uri.startsWith(ctx + "/admin")) {
            User user = (User) attr;
            if (!"ADMIN".equals(user.getRole())) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "没有访问权限");
                return false;
            }
        }
        return true;
    }
}
