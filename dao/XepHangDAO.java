package com.example.polyshop.dao;

import com.example.polyshop.entity.DongSP;
import com.example.polyshop.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class DongSPDAO {
    public List<DongSP> getAll() {
        List<DongSP> lst = new ArrayList<>();
        String sql = "SELECT Id, Ma, Ten FROM DongSP";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DongSP dsp = new DongSP();
                dsp.setId(rs.getInt(1));
                dsp.setMa(rs.getString(2));
                dsp.setTen(rs.getString(3));
                lst.add(dsp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lst;
    }

    public boolean add(DongSP dsp) {
        String sql = "INSERT INTO DongSP (Ma, Ten) VALUES (?, ?)";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, dsp.getMa());
            ps.setString(2, dsp.getTen());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(DongSP dsp) {
        String sql = "UPDATE DongSP SET Ma = ?, Ten = ? WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, dsp.getMa());
            ps.setString(2, dsp.getTen());
            ps.setInt(3, dsp.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM DongSP WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public DongSP getById(int id) {
        String sql = "SELECT Id, Ma, Ten FROM DongSP WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                DongSP dsp = new DongSP();
                dsp.setId(rs.getInt(1));
                dsp.setMa(rs.getString(2));
                dsp.setTen(rs.getString(3));
                return dsp;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
