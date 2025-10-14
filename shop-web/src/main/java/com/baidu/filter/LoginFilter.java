package com.baidu.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class LoginFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // 初始化操作，可留空
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        // 获取请求的URL
        String uri = httpRequest.getRequestURI();

        // 允许访问登录相关的URL
        if (uri.contains("/user/toLogin") || uri.contains("/user/login")|| uri.contains("/")) {
            chain.doFilter(request, response);
            return;
        }

        // 检查session中是否有用户信息
        if (session == null || session.getAttribute("user") == null) {
            // 重定向到登录页面
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/user/toLogin");
        } else {
            // 有用户信息，继续处理请求
            chain.doFilter(request, response);
        }
    }

    @Override
    public void destroy() {
        // 销毁操作，可留空
    }
}