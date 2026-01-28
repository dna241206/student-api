package com.example.polyshop.servlet;

import com.example.polyshop.entity.NhanVien;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/admin/*")
public class AdminAuthFilter implements Filter {
    public void init(FilterConfig config) throws ServletException {
    }

    public void destroy() {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws ServletException, IOException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();

        // Cho phép truy cập trang login mà không cần đăng nhập
        String uri = req.getRequestURI();
        if (uri.endsWith("/admin/login") || uri.contains("/login.jsp")) {
            chain.doFilter(request, response);
            return;
        }

        NhanVien admin = (NhanVien) session.getAttribute("admin");

        if (admin != null && admin.getIdCV() == 1) { // IdCV = 1 là Quản Lý
            chain.doFilter(request, response);
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/login");
        }
    }
}
