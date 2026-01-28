package com.example.polyshop.dao;

import com.example.polyshop.entity.NhanVien;
import com.example.polyshop.util.DBConnect;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;
public class NhanVienDAO {
    public List<NhanVien> getAll() {
        List<NhanVien> lst = new ArrayList<>();
        String sql = "SELECT Id, Ma, Ten, TenDem, Ho, GioiTinh, NgaySinh, DiaChi, Sdt, MatKhau, IdCH, IdCV, IdGuiBC, TrangThai FROM NhanVien";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setId(rs.getInt(1));
                nv.setMa(rs.getString(2));
                nv.setTen(rs.getString(3));
                nv.setTenDem(rs.getString(4));
                nv.setHo(rs.getString(5));
                nv.setGioiTinh(rs.getString(6));
                nv.setNgaySinh(rs.getDate(7));
                nv.setDiaChi(rs.getString(8));
                nv.setSdt(rs.getString(9));
                nv.setMatKhau(rs.getString(10));
                nv.setIdCH(rs.getInt(11));
                nv.setIdCV(rs.getInt(12));
                nv.setIdGuiBC(rs.getInt(13));
                nv.setTrangThai(rs.getInt(14));
                lst.add(nv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lst;
    }

    public NhanVien selectByMaAndPass(String ma, String matKhauNhapVao) {
        String sql = "SELECT Id, Ma, Ten, TenDem, Ho, GioiTinh, NgaySinh, DiaChi, Sdt, MatKhau, IdCH, IdCV, IdGuiBC, TrangThai " +
                "FROM NhanVien WHERE Ma = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, ma);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String matKhauTrongDB = rs.getString("MatKhau");

                // Kiểm tra mật khẩu bằng BCrypt
                if (BCrypt.checkpw(matKhauNhapVao, matKhauTrongDB)) {
                    NhanVien nv = new NhanVien();
                    nv.setId(rs.getInt("Id"));
                    nv.setMa(rs.getString("Ma"));
                    nv.setTen(rs.getString("Ten"));
                    nv.setTenDem(rs.getString("TenDem"));
                    nv.setHo(rs.getString("Ho"));
                    nv.setGioiTinh(rs.getString("GioiTinh"));
                    nv.setNgaySinh(rs.getDate("NgaySinh"));
                    nv.setDiaChi(rs.getString("DiaChi"));
                    nv.setSdt(rs.getString("Sdt"));
                    nv.setMatKhau(matKhauTrongDB); // giữ nguyên hash
                    nv.setIdCH(rs.getInt("IdCH"));
                    nv.setIdCV(rs.getInt("IdCV"));
                    nv.setIdGuiBC(rs.getInt("IdGuiBC"));
                    nv.setTrangThai(rs.getInt("TrangThai"));
                    return nv;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Sai mã hoặc mật khẩu
    }

    // ==================== THÊM NHÂN VIÊN - TỰ ĐỘNG BĂM MẬT KHẨU ====================
    public boolean add(NhanVien nv) throws SQLException {
        String sql = "INSERT INTO NhanVien (Ma, Ten, TenDem, Ho, GioiTinh, NgaySinh, DiaChi, Sdt, MatKhau, IdCH, IdCV, IdCV, IdGuiBC, TrangThai) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nv.getMa());
            ps.setString(2, nv.getTen());
            ps.setString(3, nv.getTenDem());
            ps.setString(4, nv.getHo());
            ps.setString(5, nv.getGioiTinh());
            ps.setDate(6, nv.getNgaySinh() != null ? new Date(nv.getNgaySinh().getTime()) : null);
            ps.setString(7, nv.getDiaChi());
            ps.setString(8, nv.getSdt());

            // BĂM MẬT KHẨU TRƯỚC KHI LƯU
            String hashed = BCrypt.hashpw(nv.getMatKhau(), BCrypt.gensalt(12));
            ps.setString(9, hashed);

            ps.setInt(10, nv.getIdCH());
            ps.setInt(11, nv.getIdCV());
            ps.setObject(12, nv.getIdGuiBC() == 0 ? null : nv.getIdGuiBC());
            ps.setInt(13, nv.getTrangThai());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            handleSQLException(e, nv.getMa());
            throw e;
        }
    }

    // ==================== CẬP NHẬT - NẾU CÓ ĐỔI MẬT KHẨU THÌ BĂM MỚI ====================
    public boolean update(NhanVien nv) throws SQLException {
        String sql = "UPDATE NhanVien SET Ma = ?, Ten = ?, TenDem = ?, Ho = ?, GioiTinh = ?, NgaySinh = ?, DiaChi = ?, Sdt = ?, MatKhau = ?, IdCH = ?, IdCV = ?, IdGuiBC = ?, TrangThai = ? WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nv.getMa());
            ps.setString(2, nv.getTen());
            ps.setString(3, nv.getTenDem());
            ps.setString(4, nv.getHo());
            ps.setString(5, nv.getGioiTinh());
            ps.setDate(6, nv.getNgaySinh() != null ? new Date(nv.getNgaySinh().getTime()) : null);
            ps.setString(7, nv.getDiaChi());
            ps.setString(8, nv.getSdt());

            // Nếu mật khẩu mới không rỗng và chưa phải dạng BCrypt → băm lại
            String mk = nv.getMatKhau();
            if (mk != null && !mk.startsWith("$2a$")) {
                mk = BCrypt.hashpw(mk, BCrypt.gensalt(12));
            }
            ps.setString(9, mk);

            ps.setInt(10, nv.getIdCH());
            ps.setInt(11, nv.getIdCV());
            ps.setObject(12, nv.getIdGuiBC() == 0 ? null : nv.getIdGuiBC());
            ps.setInt(13, nv.getTrangThai());
            ps.setInt(14, nv.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            handleSQLException(e, nv.getMa());
            throw e;
        }
    }

    // Giữ nguyên các hàm cũ của bạn (getAll, delete, getById, checkMaExists...)
    // ... (copy nguyên các hàm bạn đang có từ file cũ vào đây)

    private void handleSQLException(SQLException e, String ma) {
        if (e.getErrorCode() == 2627 || e.getErrorCode() == 2601) {
            throw new RuntimeException("Mã nhân viên " + ma + " đã tồn tại!");
        }
        if (e.getErrorCode() == 547) {
            throw new RuntimeException("Dữ liệu liên kết không hợp lệ (cửa hàng, chức vụ, người gửi BC)!");
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM NhanVien WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public NhanVien getById(int id) {
        String sql = "SELECT Id, Ma, Ten, TenDem, Ho, GioiTinh, NgaySinh, DiaChi, Sdt, MatKhau, IdCH, IdCV, IdGuiBC, TrangThai FROM NhanVien WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setId(rs.getInt(1));
                nv.setMa(rs.getString(2));
                nv.setTen(rs.getString(3));
                nv.setTenDem(rs.getString(4));
                nv.setHo(rs.getString(5));
                nv.setGioiTinh(rs.getString(6));
                nv.setNgaySinh(rs.getDate(7));
                nv.setDiaChi(rs.getString(8));
                nv.setSdt(rs.getString(9));
                nv.setMatKhau(rs.getString(10));
                nv.setIdCH(rs.getInt(11));
                nv.setIdCV(rs.getInt(12));
                nv.setIdGuiBC(rs.getInt(13));
                nv.setTrangThai(rs.getInt(14));
                return nv;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    public boolean checkMaExists(String ma) {
        String sql = "SELECT COUNT(*) FROM NhanVien WHERE Ma = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ma);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}
