package com.example.polyshop.dao;

import com.example.polyshop.entity.NSX;
import com.example.polyshop.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class NSXDAO {
    public List<NSX> getAll() {
        List<NSX> lst = new ArrayList<>();
        String sql = "SELECT Id, Ma, Ten FROM NSX";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                NSX nsx = new NSX();
                nsx.setId(rs.getInt(1));
                nsx.setMa(rs.getString(2));
                nsx.setTen(rs.getString(3));
                lst.add(nsx);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lst;
    }

    public boolean add(NSX nsx) {
        String sql = "INSERT INTO NSX (Ma, Ten) VALUES (?, ?)";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nsx.getMa());
            ps.setString(2, nsx.getTen());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(NSX nsx) {
        String sql = "UPDATE NSX SET Ma = ?, Ten = ? WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nsx.getMa());
            ps.setString(2, nsx.getTen());
            ps.setInt(3, nsx.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM NSX WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public NSX getById(int id) {
        String sql = "SELECT Id, Ma, Ten FROM NSX WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                NSX nsx = new NSX();
                nsx.setId(rs.getInt(1));
                nsx.setMa(rs.getString(2));
                nsx.setTen(rs.getString(3));
                return nsx;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
