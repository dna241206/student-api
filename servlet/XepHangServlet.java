package com.example.polyshop.servlet;

import com.example.polyshop.dao.CuaHangDAO;
import com.example.polyshop.entity.CuaHang;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "CuaHangServlet", value = {
        "/admin/cua-hang/hien-thi",
        "/admin/cua-hang/add",
        "/admin/cua-hang/update",
        "/admin/cua-hang/remove",
        "/admin/cua-hang/detail"
})
public class CuaHangServlet extends HttpServlet {
    private CuaHangDAO dao = new CuaHangDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            request.setAttribute("lst", dao.getAll());
            request.getRequestDispatcher("/admin/cuahang-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            request.getRequestDispatcher("/admin/cuahang-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                CuaHang ch = dao.getById(Integer.parseInt(id));
                request.setAttribute("cuaHang", ch);
                request.getRequestDispatcher("/admin/cuahang-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/cuahang-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/cua-hang/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                CuaHang ch = dao.getById(Integer.parseInt(id));
                request.setAttribute("cuaHang", ch);
                request.getRequestDispatcher("/admin/cuahang-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/cuahang-list.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/add")) {
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");
            String diaChi = request.getParameter("diaChi");
            String thanhPho = request.getParameter("thanhPho");
            String quocGia = request.getParameter("quocGia");

            if (ma == null || ma.isEmpty() || ten == null || ten.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ mã và tên!");
                request.getRequestDispatcher("/admin/cuahang-add.jsp").forward(request, response);
                return;
            }

            CuaHang ch = new CuaHang(0, ma, ten, diaChi, thanhPho, quocGia);
            if (dao.add(ch)) {
                response.sendRedirect("/admin/cua-hang/hien-thi");
            } else {
                request.setAttribute("error", "Thêm cửa hàng thất bại! Mã có thể đã tồn tại.");
                request.getRequestDispatcher("/admin/cuahang-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");
            String diaChi = request.getParameter("diaChi");
            String thanhPho = request.getParameter("thanhPho");
            String quocGia = request.getParameter("quocGia");

            if (id == null || id.isEmpty() || ma == null || ma.isEmpty() || ten == null || ten.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
                request.setAttribute("cuaHang", new CuaHang(Integer.parseInt(id), ma, ten, diaChi, thanhPho, quocGia));
                request.getRequestDispatcher("/admin/cuahang-update.jsp").forward(request, response);
                return;
            }

            CuaHang ch = new CuaHang(Integer.parseInt(id), ma, ten, diaChi, thanhPho, quocGia);
            if (dao.update(ch)) {
                response.sendRedirect("/admin/cua-hang/hien-thi");
            } else {
                request.setAttribute("error", "Cập nhật thất bại!");
                request.setAttribute("cuaHang", ch);
                request.getRequestDispatcher("/admin/cuahang-update.jsp").forward(request, response);
            }
        }
    }
}
