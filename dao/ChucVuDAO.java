package com.example.polyshop.dao;

import com.example.polyshop.entity.ChucVu;
import com.example.polyshop.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class ChucVuDAO {
    public List<ChucVu> getAll() {
        List<ChucVu> lst = new ArrayList<>();
        String sql = "SELECT Id, Ma, Ten FROM ChucVu";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ChucVu cv = new ChucVu();
                cv.setId(rs.getInt(1));
                cv.setMa(rs.getString(2));
                cv.setTen(rs.getString(3));
                lst.add(cv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lst;
    }

    public boolean add(ChucVu cv) {
        String sql = "INSERT INTO ChucVu (Ma, Ten) VALUES (?, ?)";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cv.getMa());
            ps.setString(2, cv.getTen());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(ChucVu cv) {
        String sql = "UPDATE ChucVu SET Ma = ?, Ten = ? WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cv.getMa());
            ps.setString(2, cv.getTen());
            ps.setInt(3, cv.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM ChucVu WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ChucVu getById(int id) {
        String sql = "SELECT Id, Ma, Ten FROM ChucVu WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ChucVu cv = new ChucVu();
                cv.setId(rs.getInt(1));
                cv.setMa(rs.getString(2));
                cv.setTen(rs.getString(3));
                return cv;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
