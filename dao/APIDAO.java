package com.example.polyshop.dao;

import com.example.polyshop.entity.MauSac;
import com.example.polyshop.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class MauSacDAO {
    public List<MauSac> getAll() {
        List<MauSac> lst = new ArrayList<>();
        String sql = "SELECT Id, Ma, Ten FROM MauSac";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                MauSac ms = new MauSac();
                ms.setId(rs.getInt(1));
                ms.setMa(rs.getString(2));
                ms.setTen(rs.getString(3));
                lst.add(ms);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lst;
    }

    public boolean add(MauSac ms) {
        String sql = "INSERT INTO MauSac (Ma, Ten) VALUES (?, ?)";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ms.getMa());
            ps.setString(2, ms.getTen());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(MauSac ms) {
        String sql = "UPDATE MauSac SET Ma = ?, Ten = ? WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ms.getMa());
            ps.setString(2, ms.getTen());
            ps.setInt(3, ms.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM MauSac WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public MauSac getById(int id) {
        String sql = "SELECT Id, Ma, Ten FROM MauSac WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                MauSac ms = new MauSac();
                ms.setId(rs.getInt(1));
                ms.setMa(rs.getString(2));
                ms.setTen(rs.getString(3));
                return ms;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
