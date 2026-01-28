package com.example.polyshop.servlet;

import com.example.polyshop.dao.SanPhamDAO;
import com.example.polyshop.entity.SanPham;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "SanPhamServlet", value = {
        "/admin/san-pham/hien-thi",
        "/admin/san-pham/add",
        "/admin/san-pham/update",
        "/admin/san-pham/remove",
        "/admin/san-pham/detail"
})
public class SanPhamServlet extends HttpServlet {
    private SanPhamDAO dao = new SanPhamDAO();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            request.setAttribute("lst", dao.getAll());
            request.getRequestDispatcher("/admin/sanpham-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            request.getRequestDispatcher("/admin/sanpham-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                SanPham sp = dao.getById(Integer.parseInt(id));
                request.setAttribute("sanPham", sp);
                request.getRequestDispatcher("/admin/sanpham-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/sanpham-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/san-pham/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                SanPham sp = dao.getById(Integer.parseInt(id));
                request.setAttribute("sanPham", sp);
                request.getRequestDispatcher("/admin/sanpham-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/sanpham-list.jsp").forward(request, response);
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
                request.getRequestDispatcher("/admin/sanpham-add.jsp").forward(request, response);
                return;
            }

            SanPham sp = new SanPham(0, ma, ten);
            if (dao.add(sp)) {
                response.sendRedirect("/admin/san-pham/hien-thi");
            } else {
                request.setAttribute("error", "Thêm sản phẩm thất bại! Mã có thể đã tồn tại.");
                request.getRequestDispatcher("/admin/sanpham-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");

            if (id == null || id.isEmpty() || ma == null || ma.isEmpty() || ten == null || ten.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
                request.setAttribute("sanPham", new SanPham(Integer.parseInt(id), ma, ten));
                request.getRequestDispatcher("/admin/sanpham-update.jsp").forward(request, response);
                return;
            }

            SanPham sp = new SanPham(Integer.parseInt(id), ma, ten);
            if (dao.update(sp)) {
                response.sendRedirect("/admin/san-pham/hien-thi");
            } else {
                request.setAttribute("error", "Cập nhật thất bại!");
                request.setAttribute("sanPham", sp);
                request.getRequestDispatcher("/admin/sanpham-update.jsp").forward(request, response);
            }
        }
    }
}
