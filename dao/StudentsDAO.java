package com.example.polyshop.dao;

import com.example.polyshop.entity.CuaHang;
import com.example.polyshop.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class CuaHangDAO {
    public List<CuaHang> getAll() {
        List<CuaHang> lst = new ArrayList<>();
        String sql = "SELECT Id, Ma, Ten, DiaChi, ThanhPho, QuocGia FROM CuaHang";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                CuaHang ch = new CuaHang();
                ch.setId(rs.getInt(1));
                ch.setMa(rs.getString(2));
                ch.setTen(rs.getString(3));
                ch.setDiaChi(rs.getString(4));
                ch.setThanhPho(rs.getString(5));
                ch.setQuocGia(rs.getString(6));
                lst.add(ch);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lst;
    }

    public boolean add(CuaHang ch) {
        String sql = "INSERT INTO CuaHang (Ma, Ten, DiaChi, ThanhPho, QuocGia) VALUES (?, ?, ?, ?, ?)";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ch.getMa());
            ps.setString(2, ch.getTen());
            ps.setString(3, ch.getDiaChi());
            ps.setString(4, ch.getThanhPho());
            ps.setString(5, ch.getQuocGia());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(CuaHang ch) {
        String sql = "UPDATE CuaHang SET Ma = ?, Ten = ?, DiaChi = ?, ThanhPho = ?, QuocGia = ? WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ch.getMa());
            ps.setString(2, ch.getTen());
            ps.setString(3, ch.getDiaChi());
            ps.setString(4, ch.getThanhPho());
            ps.setString(5, ch.getQuocGia());
            ps.setInt(6, ch.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM CuaHang WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public CuaHang getById(int id) {
        String sql = "SELECT Id, Ma, Ten, DiaChi, ThanhPho, QuocGia FROM CuaHang WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                CuaHang ch = new CuaHang();
                ch.setId(rs.getInt(1));
                ch.setMa(rs.getString(2));
                ch.setTen(rs.getString(3));
                ch.setDiaChi(rs.getString(4));
                ch.setThanhPho(rs.getString(5));
                ch.setQuocGia(rs.getString(6));
                return ch;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
