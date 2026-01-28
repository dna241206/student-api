package com.example.polyshop.servlet;

import com.example.polyshop.dao.ChucVuDAO;
import com.example.polyshop.entity.ChucVu;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "ChucVuServlet", value = {
        "/admin/chuc-vu/hien-thi",
        "/admin/chuc-vu/add",
        "/admin/chuc-vu/update",
        "/admin/chuc-vu/remove",
        "/admin/chuc-vu/detail"
})
public class ChucVuServlet extends HttpServlet {
    private ChucVuDAO dao = new ChucVuDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            request.setAttribute("lst", dao.getAll());
            request.getRequestDispatcher("/admin/chucvu-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            request.getRequestDispatcher("/admin/chucvu-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                ChucVu cv = dao.getById(Integer.parseInt(id));
                request.setAttribute("chucVu", cv);
                request.getRequestDispatcher("/admin/chucvu-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/chucvu-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/chuc-vu/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                ChucVu cv = dao.getById(Integer.parseInt(id));
                request.setAttribute("chucVu", cv);
                request.getRequestDispatcher("/admin/chucvu-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/chucvu-list.jsp").forward(request, response);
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
                request.getRequestDispatcher("/admin/chucvu-add.jsp").forward(request, response);
                return;
            }

            ChucVu cv = new ChucVu(0, ma, ten);
            if (dao.add(cv)) {
                response.sendRedirect("/admin/chuc-vu/hien-thi");
            } else {
                request.setAttribute("error", "Thêm chức vụ thất bại! Mã có thể đã tồn tại.");
                request.getRequestDispatcher("/admin/chucvu-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");

            if (id == null || id.isEmpty() || ma == null || ma.isEmpty() || ten == null || ten.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
                request.setAttribute("chucVu", new ChucVu(Integer.parseInt(id), ma, ten));
                request.getRequestDispatcher("/admin/chucvu-update.jsp").forward(request, response);
                return;
            }

            ChucVu cv = new ChucVu(Integer.parseInt(id), ma, ten);
            if (dao.update(cv)) {
                response.sendRedirect("/admin/chuc-vu/hien-thi");
            } else {
                request.setAttribute("error", "Cập nhật thất bại!");
                request.setAttribute("chucVu", cv);
                request.getRequestDispatcher("/admin/chucvu-update.jsp").forward(request, response);
            }
        }
    }
}
