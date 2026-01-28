package com.example.polyshop.dao;

import com.example.polyshop.entity.ChiTietSP;
import com.example.polyshop.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class ChiTietSPDAO {
    public List<ChiTietSP> getAll() {
        List<ChiTietSP> lst = new ArrayList<>();
        String sql = "SELECT Id, IdSP, IdNSX, IdMauSac, IdDongSP, NamBH, MoTa, SoLuongTon, GiaNhap, GiaBan FROM ChiTietSP";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ChiTietSP ct = new ChiTietSP();
                ct.setId(rs.getInt(1));
                ct.setIdSP(rs.getInt(2));
                ct.setIdNSX(rs.getInt(3));
                ct.setIdMauSac(rs.getInt(4));
                ct.setIdDongSP(rs.getInt(5));
                ct.setNamBH(rs.getInt(6));
                ct.setMoTa(rs.getString(7));
                ct.setSoLuongTon(rs.getInt(8));
                ct.setGiaNhap(rs.getDouble(9));
                ct.setGiaBan(rs.getDouble(10));
                lst.add(ct);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lst;
    }

    public boolean add(ChiTietSP ct) {
        String sql = "INSERT INTO ChiTietSP (IdSP, IdNSX, IdMauSac, IdDongSP, NamBH, MoTa, SoLuongTon, GiaNhap, GiaBan) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, ct.getIdSP());
            ps.setInt(2, ct.getIdNSX());
            ps.setInt(3, ct.getIdMauSac());
            ps.setInt(4, ct.getIdDongSP());
            ps.setInt(5, ct.getNamBH());
            ps.setString(6, ct.getMoTa());
            ps.setInt(7, ct.getSoLuongTon());
            ps.setDouble(8, ct.getGiaNhap());
            ps.setDouble(9, ct.getGiaBan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(ChiTietSP ct) {
        String sql = "UPDATE ChiTietSP SET IdSP = ?, IdNSX = ?, IdMauSac = ?, IdDongSP = ?, NamBH = ?, MoTa = ?, SoLuongTon = ?, GiaNhap = ?, GiaBan = ? WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, ct.getIdSP());
            ps.setInt(2, ct.getIdNSX());
            ps.setInt(3, ct.getIdMauSac());
            ps.setInt(4, ct.getIdDongSP());
            ps.setInt(5, ct.getNamBH());
            ps.setString(6, ct.getMoTa());
            ps.setInt(7, ct.getSoLuongTon());
            ps.setDouble(8, ct.getGiaNhap());
            ps.setDouble(9, ct.getGiaBan());
            ps.setInt(10, ct.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM ChiTietSP WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ChiTietSP getById(int id) {
        String sql = "SELECT Id, IdSP, IdNSX, IdMauSac, IdDongSP, NamBH, MoTa, SoLuongTon, GiaNhap, GiaBan FROM ChiTietSP WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ChiTietSP ct = new ChiTietSP();
                ct.setId(rs.getInt(1));
                ct.setIdSP(rs.getInt(2));
                ct.setIdNSX(rs.getInt(3));
                ct.setIdMauSac(rs.getInt(4));
                ct.setIdDongSP(rs.getInt(5));
                ct.setNamBH(rs.getInt(6));
                ct.setMoTa(rs.getString(7));
                ct.setSoLuongTon(rs.getInt(8));
                ct.setGiaNhap(rs.getDouble(9));
                ct.setGiaBan(rs.getDouble(10));
                return ct;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
