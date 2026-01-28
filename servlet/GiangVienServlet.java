package com.example.polyshop.servlet;

import com.example.polyshop.dao.KhachHangDAO;
import com.example.polyshop.entity.KhachHang;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(name = "KhachHangServlet", value = {
        "/admin/khach-hang/hien-thi",
        "/admin/khach-hang/add",
        "/admin/khach-hang/update",
        "/admin/khach-hang/remove",
        "/admin/khach-hang/detail"
})
public class KhachHangServlet extends HttpServlet {
    private KhachHangDAO dao = new KhachHangDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            request.setAttribute("lst", dao.getAll());
            request.getRequestDispatcher("/admin/khachhang-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            request.getRequestDispatcher("/admin/khachhang-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                KhachHang kh = dao.getById(Integer.parseInt(id));
                request.setAttribute("khachHang", kh);
                request.getRequestDispatcher("/admin/khachhang-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/khachhang-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/khach-hang/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                KhachHang kh = dao.getById(Integer.parseInt(id));
                request.setAttribute("khachHang", kh);
                request.getRequestDispatcher("/admin/khachhang-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/khachhang-list.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        if (uri.contains("/add")) {
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");
            String tenDem = request.getParameter("tenDem");
            String ho = request.getParameter("ho");
            String ngaySinhStr = request.getParameter("ngaySinh");
            String sdt = request.getParameter("sdt");
            String diaChi = request.getParameter("diaChi");
            String thanhPho = request.getParameter("thanhPho");
            String quocGia = request.getParameter("quocGia");
            String matKhau = request.getParameter("matKhau");

            if (ma == null || ma.isEmpty() || ten == null || ten.isEmpty() || matKhau == null || matKhau.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ mã, tên và mật khẩu!");
                request.getRequestDispatcher("/admin/khachhang-add.jsp").forward(request, response);
                return;
            }

            try {
                KhachHang kh = new KhachHang();
                kh.setMa(ma);
                kh.setTen(ten);
                kh.setTenDem(tenDem != null ? tenDem : "");
                kh.setHo(ho != null ? ho : "");
                kh.setNgaySinh(ngaySinhStr != null && !ngaySinhStr.isEmpty() ? sdf.parse(ngaySinhStr) : null);
                kh.setSdt(sdt != null ? sdt : "");
                kh.setDiaChi(diaChi != null ? diaChi : "");
                kh.setThanhPho(thanhPho != null ? thanhPho : "");
                kh.setQuocGia(quocGia != null ? quocGia : "");
                kh.setMatKhau(matKhau);

                if (dao.add(kh)) {
                    response.sendRedirect("/admin/khach-hang/hien-thi");
                } else {
                    request.setAttribute("error", "Thêm khách hàng thất bại! Mã có thể đã tồn tại.");
                    request.getRequestDispatcher("/admin/khachhang-add.jsp").forward(request, response);
                }
            } catch (Exception e) {
                request.setAttribute("error", "Lỗi định dạng dữ liệu!");
                request.getRequestDispatcher("/admin/khachhang-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");
            String tenDem = request.getParameter("tenDem");
            String ho = request.getParameter("ho");
            String ngaySinhStr = request.getParameter("ngaySinh");
            String sdt = request.getParameter("sdt");
            String diaChi = request.getParameter("diaChi");
            String thanhPho = request.getParameter("thanhPho");
            String quocGia = request.getParameter("quocGia");
            String matKhau = request.getParameter("matKhau");

            if (id == null || id.isEmpty() || ma == null || ma.isEmpty() || ten == null || ten.isEmpty() || matKhau == null || matKhau.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
                KhachHang kh = new KhachHang();
                kh.setId(Integer.parseInt(id));
                kh.setMa(ma);
                kh.setTen(ten);
                kh.setTenDem(tenDem);
                kh.setHo(ho);
                try {
                    kh.setNgaySinh(ngaySinhStr != null && !ngaySinhStr.isEmpty() ? sdf.parse(ngaySinhStr) : null);
                } catch (Exception e) {
                    kh.setNgaySinh(null);
                }
                kh.setSdt(sdt);
                kh.setDiaChi(diaChi);
                kh.setThanhPho(thanhPho);
                kh.setQuocGia(quocGia);
                kh.setMatKhau(matKhau);
                request.setAttribute("khachHang", kh);
                request.getRequestDispatcher("/admin/khachhang-update.jsp").forward(request, response);
                return;
            }

            try {
                KhachHang kh = new KhachHang();
                kh.setId(Integer.parseInt(id));
                kh.setMa(ma);
                kh.setTen(ten);
                kh.setTenDem(tenDem != null ? tenDem : "");
                kh.setHo(ho != null ? ho : "");
                kh.setNgaySinh(ngaySinhStr != null && !ngaySinhStr.isEmpty() ? sdf.parse(ngaySinhStr) : null);
                kh.setSdt(sdt != null ? sdt : "");
                kh.setDiaChi(diaChi != null ? diaChi : "");
                kh.setThanhPho(thanhPho != null ? thanhPho : "");
                kh.setQuocGia(quocGia != null ? quocGia : "");
                kh.setMatKhau(matKhau);

                if (dao.update(kh)) {
                    response.sendRedirect("/admin/khach-hang/hien-thi");
                } else {
                    request.setAttribute("error", "Cập nhật thất bại!");
                    request.setAttribute("khachHang", kh);
                    request.getRequestDispatcher("/admin/khachhang-update.jsp").forward(request, response);
                }
            } catch (Exception e) {
                request.setAttribute("error", "Lỗi định dạng dữ liệu!");
                request.setAttribute("khachHang", dao.getById(Integer.parseInt(id)));
                request.getRequestDispatcher("/admin/khachhang-update.jsp").forward(request, response);
            }
        }
    }
}
