package com.example.polyshop.servlet;

import com.example.polyshop.dao.NSXDAO;
import com.example.polyshop.entity.NSX;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "NSXServlet", value = {
        "/admin/nsx/hien-thi",
        "/admin/nsx/add",
        "/admin/nsx/update",
        "/admin/nsx/remove",
        "/admin/nsx/detail"
})
public class NSXServlet extends HttpServlet {
    private NSXDAO dao = new NSXDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            request.setAttribute("lst", dao.getAll());
            request.getRequestDispatcher("/admin/nsx-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            request.getRequestDispatcher("/admin/nsx-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                NSX nsx = dao.getById(Integer.parseInt(id));
                request.setAttribute("nsx", nsx);
                request.getRequestDispatcher("/admin/nsx-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/nsx-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/nsx/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                NSX nsx = dao.getById(Integer.parseInt(id));
                request.setAttribute("nsx", nsx);
                request.getRequestDispatcher("/admin/nsx-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/nsx-list.jsp").forward(request, response);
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
                request.getRequestDispatcher("/admin/nsx-add.jsp").forward(request, response);
                return;
            }

            NSX nsx = new NSX(0, ma, ten);
            if (dao.add(nsx)) {
                response.sendRedirect("/admin/nsx/hien-thi");
            } else {
                request.setAttribute("error", "Thêm nhà sản xuất thất bại! Mã có thể đã tồn tại.");
                request.getRequestDispatcher("/admin/nsx-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");

            if (id == null || id.isEmpty() || ma == null || ma.isEmpty() || ten == null || ten.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
                request.setAttribute("nsx", new NSX(Integer.parseInt(id), ma, ten));
                request.getRequestDispatcher("/admin/nsx-update.jsp").forward(request, response);
                return;
            }

            NSX nsx = new NSX(Integer.parseInt(id), ma, ten);
            if (dao.update(nsx)) {
                response.sendRedirect("/admin/nsx/hien-thi");
            } else {
                request.setAttribute("error", "Cập nhật thất bại!");
                request.setAttribute("nsx", nsx);
                request.getRequestDispatcher("/admin/nsx-update.jsp").forward(request, response);
            }
        }
    }
}
