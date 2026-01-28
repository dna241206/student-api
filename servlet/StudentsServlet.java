package com.example.polyshop.servlet;

import com.example.polyshop.dao.DongSPDAO;
import com.example.polyshop.entity.DongSP;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "DongSPServlet", value = {
        "/admin/dong-sp/hien-thi",
        "/admin/dong-sp/add",
        "/admin/dong-sp/update",
        "/admin/dong-sp/remove",
        "/admin/dong-sp/detail"
})
public class DongSPServlet extends HttpServlet {
    private DongSPDAO dao = new DongSPDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            request.setAttribute("lst", dao.getAll());
            request.getRequestDispatcher("/admin/dongsp-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            request.getRequestDispatcher("/admin/dongsp-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                DongSP dsp = dao.getById(Integer.parseInt(id));
                request.setAttribute("dongSP", dsp);
                request.getRequestDispatcher("/admin/dongsp-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/dongsp-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/dong-sp/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                DongSP dsp = dao.getById(Integer.parseInt(id));
                request.setAttribute("dongSP", dsp);
                request.getRequestDispatcher("/admin/dongsp-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/dongsp-list.jsp").forward(request, response);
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
                request.getRequestDispatcher("/admin/dongsp-add.jsp").forward(request, response);
                return;
            }

            DongSP dsp = new DongSP(0, ma, ten);
            if (dao.add(dsp)) {
                response.sendRedirect("/admin/dong-sp/hien-thi");
            } else {
                request.setAttribute("error", "Thêm dòng sản phẩm thất bại! Mã có thể đã tồn tại.");
                request.getRequestDispatcher("/admin/dongsp-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");

            if (id == null || id.isEmpty() || ma == null || ma.isEmpty() || ten == null || ten.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
                request.setAttribute("dongSP", new DongSP(Integer.parseInt(id), ma, ten));
                request.getRequestDispatcher("/admin/dongsp-update.jsp").forward(request, response);
                return;
            }

            DongSP dsp = new DongSP(Integer.parseInt(id), ma, ten);
            if (dao.update(dsp)) {
                response.sendRedirect("/admin/dong-sp/hien-thi");
            } else {
                request.setAttribute("error", "Cập nhật thất bại!");
                request.setAttribute("dongSP", dsp);
                request.getRequestDispatcher("/admin/dongsp-update.jsp").forward(request, response);
            }
        }
    }
}
