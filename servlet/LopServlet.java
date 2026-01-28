package com.example.polyshop.servlet;

import com.example.polyshop.dao.NhanVienDAO;
import com.example.polyshop.entity.NhanVien;
import com.example.polyshop.dao.CuaHangDAO;
import com.example.polyshop.entity.CuaHang;
import com.example.polyshop.dao.ChucVuDAO;
import com.example.polyshop.entity.ChucVu;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet(name = "NhanVienServlet", value = {
        "/admin/nhan-vien/hien-thi",
        "/admin/nhan-vien/add",
        "/admin/nhan-vien/update",
        "/admin/nhan-vien/remove",
        "/admin/nhan-vien/detail"
})
public class NhanVienServlet extends HttpServlet {
    private NhanVienDAO dao = new NhanVienDAO();
    private CuaHangDAO cuaHangDAO = new CuaHangDAO();
    private ChucVuDAO chucVuDAO = new ChucVuDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            request.setAttribute("lst", dao.getAll());
            request.getRequestDispatcher("/admin/nhanvien-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            List<CuaHang> cuaHangList = cuaHangDAO.getAll();
            List<ChucVu> chucVuList = chucVuDAO.getAll();
            request.setAttribute("cuaHangList", cuaHangList);
            request.setAttribute("chucVuList", chucVuList);
            request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                NhanVien nv = dao.getById(Integer.parseInt(id));
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                request.setAttribute("nhanVien", nv);
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/nhanvien-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/nhan-vien/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                NhanVien nv = dao.getById(Integer.parseInt(id));
                request.setAttribute("nhanVien", nv);
                request.getRequestDispatcher("/admin/nhanvien-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/nhanvien-list.jsp").forward(request, response);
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
            String gioiTinh = request.getParameter("gioiTinh");
            String ngaySinhStr = request.getParameter("ngaySinh");
            String diaChi = request.getParameter("diaChi");
            String sdt = request.getParameter("sdt");
            String matKhau = request.getParameter("matKhau");
            String idCH = request.getParameter("idCH");
            String idCV = request.getParameter("idCV");
            String idGuiBC = request.getParameter("idGuiBC");
            String trangThai = request.getParameter("trangThai");

            // Kiểm tra dữ liệu bắt buộc
            if (ma == null || ma.isEmpty() || ten == null || ten.isEmpty() || matKhau == null || matKhau.isEmpty() ||
                    idCH == null || idCH.isEmpty() || idCV == null || idCV.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ mã, tên, mật khẩu, cửa hàng và chức vụ!");
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
                return;
            }

            // Kiểm tra mã trùng
            if (dao.checkMaExists(ma)) {
                request.setAttribute("error", "Mã nhân viên " + ma + " đã tồn tại!");
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
                return;
            }

            // Kiểm tra IdGuiBC
            if (idGuiBC != null && !idGuiBC.isEmpty() && !idGuiBC.equals("0")) {
                NhanVien manager = dao.getById(Integer.parseInt(idGuiBC));
                if (manager == null) {
                    request.setAttribute("error", "Người quản lý (ID: " + idGuiBC + ") không tồn tại!");
                    List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                    List<ChucVu> chucVuList = chucVuDAO.getAll();
                    List<NhanVien> nhanVienList = dao.getAll();
                    request.setAttribute("cuaHangList", cuaHangList);
                    request.setAttribute("chucVuList", chucVuList);
                    request.setAttribute("nhanVienList", nhanVienList);
                    request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
                    return;
                }
            }

            // Kiểm tra IdCH và IdCV
            CuaHang cuaHang = cuaHangDAO.getById(Integer.parseInt(idCH));
            ChucVu chucVu = chucVuDAO.getById(Integer.parseInt(idCV));
            if (cuaHang == null || chucVu == null) {
                request.setAttribute("error", "Cửa hàng hoặc chức vụ không tồn tại!");
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
                return;
            }

            try {
                NhanVien nv = new NhanVien();
                nv.setMa(ma);
                nv.setTen(ten);
                nv.setTenDem(tenDem != null ? tenDem : "");
                nv.setHo(ho != null ? ho : "");
                nv.setGioiTinh(gioiTinh != null ? gioiTinh : "");
                nv.setNgaySinh(ngaySinhStr != null && !ngaySinhStr.isEmpty() ? sdf.parse(ngaySinhStr) : null);
                nv.setDiaChi(diaChi != null ? diaChi : "");
                nv.setSdt(sdt != null ? sdt : "");
                nv.setMatKhau(matKhau);
                nv.setIdCH(Integer.parseInt(idCH));
                nv.setIdCV(Integer.parseInt(idCV));
                nv.setIdGuiBC(idGuiBC != null && !idGuiBC.isEmpty() && !idGuiBC.equals("0") ? Integer.parseInt(idGuiBC) : 0);
                nv.setTrangThai(trangThai != null && !trangThai.isEmpty() ? Integer.parseInt(trangThai) : 0);

                dao.add(nv);
                response.sendRedirect("/admin/nhan-vien/hien-thi");
            } catch (SQLException e) {
                String errorMsg = e.getMessage();
                request.setAttribute("error", errorMsg);
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
            } catch (Exception e) {
                request.setAttribute("error", "Lỗi định dạng dữ liệu: " + e.getMessage());
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");
            String tenDem = request.getParameter("tenDem");
            String ho = request.getParameter("ho");
            String gioiTinh = request.getParameter("gioiTinh");
            String ngaySinhStr = request.getParameter("ngaySinh");
            String diaChi = request.getParameter("diaChi");
            String sdt = request.getParameter("sdt");
            String matKhau = request.getParameter("matKhau");
            String idCH = request.getParameter("idCH");
            String idCV = request.getParameter("idCV");
            String idGuiBC = request.getParameter("idGuiBC");
            String trangThai = request.getParameter("trangThai");

            // Kiểm tra dữ liệu bắt buộc
            if (id == null || id.isEmpty() || ma == null || ma.isEmpty() || ten == null || ten.isEmpty() ||
                    matKhau == null || matKhau.isEmpty() || idCH == null || idCH.isEmpty() || idCV == null || idCV.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ mã, tên, mật khẩu, cửa hàng và chức vụ!");
                NhanVien nv = new NhanVien();
                nv.setId(id != null && !id.isEmpty() ? Integer.parseInt(id) : 0);
                nv.setMa(ma);
                nv.setTen(ten);
                nv.setTenDem(tenDem);
                nv.setHo(ho);
                nv.setGioiTinh(gioiTinh);
                try {
                    nv.setNgaySinh(ngaySinhStr != null && !ngaySinhStr.isEmpty() ? sdf.parse(ngaySinhStr) : null);
                } catch (Exception e) {
                    nv.setNgaySinh(null);
                }
                nv.setDiaChi(diaChi);
                nv.setSdt(sdt);
                nv.setMatKhau(matKhau);
                nv.setIdCH(idCH != null && !idCH.isEmpty() ? Integer.parseInt(idCH) : 0);
                nv.setIdCV(idCV != null && !idCV.isEmpty() ? Integer.parseInt(idCV) : 0);
                nv.setIdGuiBC(idGuiBC != null && !idGuiBC.isEmpty() && !idGuiBC.equals("0") ? Integer.parseInt(idGuiBC) : 0);
                nv.setTrangThai(trangThai != null && !trangThai.isEmpty() ? Integer.parseInt(trangThai) : 0);
                request.setAttribute("nhanVien", nv);
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
                return;
            }

            // Kiểm tra mã trùng (trừ chính nhân viên đang cập nhật)
            NhanVien existingNV = dao.getById(Integer.parseInt(id));
            if (!ma.equals(existingNV.getMa()) && dao.checkMaExists(ma)) {
                request.setAttribute("error", "Mã nhân viên " + ma + " đã tồn tại!");
                request.setAttribute("nhanVien", existingNV);
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
                return;
            }

            // Kiểm tra IdGuiBC
            if (idGuiBC != null && !idGuiBC.isEmpty() && !idGuiBC.equals("0")) {
                NhanVien manager = dao.getById(Integer.parseInt(idGuiBC));
                if (manager == null) {
                    request.setAttribute("error", "Người quản lý (ID: " + idGuiBC + ") không tồn tại!");
                    request.setAttribute("nhanVien", existingNV);
                    List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                    List<ChucVu> chucVuList = chucVuDAO.getAll();
                    List<NhanVien> nhanVienList = dao.getAll();
                    request.setAttribute("cuaHangList", cuaHangList);
                    request.setAttribute("chucVuList", chucVuList);
                    request.setAttribute("nhanVienList", nhanVienList);
                    request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
                    return;
                }
                // Kiểm tra nhân viên không tự làm quản lý của chính mình
                if (Integer.parseInt(idGuiBC) == Integer.parseInt(id)) {
                    request.setAttribute("error", "Nhân viên không thể tự làm quản lý của chính mình!");
                    request.setAttribute("nhanVien", existingNV);
                    List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                    List<ChucVu> chucVuList = chucVuDAO.getAll();
                    List<NhanVien> nhanVienList = dao.getAll();
                    request.setAttribute("cuaHangList", cuaHangList);
                    request.setAttribute("chucVuList", chucVuList);
                    request.setAttribute("nhanVienList", nhanVienList);
                    request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
                    return;
                }
            }

            // Kiểm tra IdCH và IdCV
            CuaHang cuaHang = cuaHangDAO.getById(Integer.parseInt(idCH));
            ChucVu chucVu = chucVuDAO.getById(Integer.parseInt(idCV));
            if (cuaHang == null || chucVu == null) {
                request.setAttribute("error", "Cửa hàng hoặc chức vụ không tồn tại!");
                request.setAttribute("nhanVien", existingNV);
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
                return;
            }

            try {
                NhanVien nv = new NhanVien();
                nv.setId(Integer.parseInt(id));
                nv.setMa(ma);
                nv.setTen(ten);
                nv.setTenDem(tenDem != null ? tenDem : "");
                nv.setHo(ho != null ? ho : "");
                nv.setGioiTinh(gioiTinh != null ? gioiTinh : "");
                nv.setNgaySinh(ngaySinhStr != null && !ngaySinhStr.isEmpty() ? sdf.parse(ngaySinhStr) : null);
                nv.setDiaChi(diaChi != null ? diaChi : "");
                nv.setSdt(sdt != null ? sdt : "");
                nv.setMatKhau(matKhau);
                nv.setIdCH(Integer.parseInt(idCH));
                nv.setIdCV(Integer.parseInt(idCV));
                nv.setIdGuiBC(idGuiBC != null && !idGuiBC.isEmpty() && !idGuiBC.equals("0") ? Integer.parseInt(idGuiBC) : 0);
                nv.setTrangThai(trangThai != null && !trangThai.isEmpty() ? Integer.parseInt(trangThai) : 0);

                dao.update(nv);
                response.sendRedirect("/admin/nhan-vien/hien-thi");
            } catch (SQLException e) {
                String errorMsg = e.getMessage();
                request.setAttribute("error", errorMsg);
                request.setAttribute("nhanVien", dao.getById(Integer.parseInt(id)));
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
            } catch (Exception e) {
                request.setAttribute("error", "Lỗi định dạng dữ liệu: " + e.getMessage());
                request.setAttribute("nhanVien", dao.getById(Integer.parseInt(id)));
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                List<NhanVien> nhanVienList = dao.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.setAttribute("nhanVienList", nhanVienList);
                request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
            }
        }
    }
}
