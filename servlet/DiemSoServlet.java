package com.example.polyshop.servlet;

import com.example.polyshop.dao.MauSacDAO;
import com.example.polyshop.entity.MauSac;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "MauSacServlet", value = {
        "/admin/mau-sac/hien-thi",
        "/admin/mau-sac/add",
        "/admin/mau-sac/update",
        "/admin/mau-sac/remove",
        "/admin/mau-sac/detail"
})
public class MauSacServlet extends HttpServlet {
    private MauSacDAO dao = new MauSacDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            request.setAttribute("lst", dao.getAll());
            request.getRequestDispatcher("/admin/mausac-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            request.getRequestDispatcher("/admin/mausac-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                MauSac ms = dao.getById(Integer.parseInt(id));
                request.setAttribute("mauSac", ms);
                request.getRequestDispatcher("/admin/mausac-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/mausac-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/mau-sac/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                MauSac ms = dao.getById(Integer.parseInt(id));
                request.setAttribute("mauSac", ms);
                request.getRequestDispatcher("/admin/mausac-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/mausac-list.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/add")) {
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");

            if (ma == null || ma.isEmpty() || ten == null || ten.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ mã và tên!");
                request.getRequestDispatcher("/admin/mausac-add.jsp").forward(request, response);
                return;
            }

            MauSac ms = new MauSac(0, ma, ten);
            if (dao.add(ms)) {
                response.sendRedirect("/admin/mau-sac/hien-thi");
            } else {
                request.setAttribute("error", "Thêm màu sắc thất bại! Mã có thể đã tồn tại.");
                request.getRequestDispatcher("/admin/mausac-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");

            if (id == null || id.isEmpty() || ma == null || ma.isEmpty() || ten == null || ten.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
                request.setAttribute("mauSac", new MauSac(Integer.parseInt(id), ma, ten));
                request.getRequestDispatcher("/admin/mausac-update.jsp").forward(request, response);
                return;
            }

            MauSac ms = new MauSac(Integer.parseInt(id), ma, ten);
            if (dao.update(ms)) {
                response.sendRedirect("/admin/mau-sac/hien-thi");
            } else {
                request.setAttribute("error", "Cập nhật thất bại!");
                request.setAttribute("mauSac", ms);
                request.getRequestDispatcher("/admin/mausac-update.jsp").forward(request, response);
            }
        }
    }
}
