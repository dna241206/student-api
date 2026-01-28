package com.example.polyshop.servlet;

import com.example.polyshop.dao.NhanVienDAO;
import com.example.polyshop.entity.NhanVien;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {
    private final NhanVienDAO dao = new NhanVienDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        if (session.getAttribute("admin") != null) {
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard.jsp");
            return;
        }
        req.getRequestDispatcher("/admin/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String ma = req.getParameter("ma");
        String matKhau = req.getParameter("matKhau");

        // Đây chính là đoạn bạn đang hỏi
        NhanVien nv = dao.selectByMaAndPass(ma, matKhau);   // Dùng hàm mới có BCrypt

        if (nv != null && nv.getIdCV() == 1) {   // IdCV = 1 là Quản Lý
            HttpSession session = req.getSession();
            session.setAttribute("admin", nv);   // Lưu thông tin admin vào session
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard.jsp");
        } else {
            req.setAttribute("error", "Sai mã nhân viên, mật khẩu hoặc bạn không phải Quản Lý!");
            req.getRequestDispatcher("/admin/login.jsp").forward(req, resp);
        }
    }
}