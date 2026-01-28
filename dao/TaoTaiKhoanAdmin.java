package com.example.polyshop.dao;

import com.example.polyshop.entity.NhanVien;

import java.sql.SQLException;

public class TaoTaiKhoanAdmin {
    public static void main(String[] args) {
        NhanVien nv = new NhanVien();
        nv.setMa("ADMIN");           // Mã đăng nhập
        nv.setHo("Quản");            // Họ
        nv.setTen("Trị");            // Tên
        nv.setMatKhau("admin123");   // Mật khẩu ban đầu → sẽ tự băm
        nv.setIdCV(1);              // 1 = Quản lý (rất quan trọng!)
        nv.setTrangThai(1);          // 1 = Đang làm việc

        // Các trường khác để trống cũng được (IdCH, IdGuiBC, Sdt, v.v.)

        try {
            boolean success = new NhanVienDAO().add(nv);
            if (success) {
                System.out.println("TẠO TÀI KHOẢN ADMIN THÀNH CÔNG!");
                System.out.println("Đăng nhập bằng:");
                System.out.println("   Mã nhân viên:ADMIN");
                System.out.println("   Mật khẩu   :admin123");
            } else {
                System.out.println("Thất bại! Có lỗi xảy ra.");
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("đã tồn tại")) {
                System.out.println("Tài khoản ADMIN đã tồn tại rồi! Không cần tạo lại.");
            } else {
                e.printStackTrace();
            }
        }
    }
}
