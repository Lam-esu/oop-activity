package com.secureapp.dao;

import com.secureapp.config.Database;
import com.secureapp.model.Record;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecordDAO {
    public List<Record> findAll() throws SQLException {
        List<Record> records = new ArrayList<>();
        String sql = "SELECT id, title, description, category, created_by FROM records ORDER BY id DESC";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                records.add(mapRecord(rs));
            }
        }

        return records;
    }

    public void create(Record record) throws SQLException {
        String sql = "INSERT INTO records (title, description, category, created_by) VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, record.getTitle());
            stmt.setString(2, record.getDescription());
            stmt.setString(3, record.getCategory());
            stmt.setInt(4, record.getCreatedBy());
            stmt.executeUpdate();
        }
    }

    public void update(Record record) throws SQLException {
        String sql = "UPDATE records SET title = ?, description = ?, category = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, record.getTitle());
            stmt.setString(2, record.getDescription());
            stmt.setString(3, record.getCategory());
            stmt.setInt(4, record.getId());
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM records WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private Record mapRecord(ResultSet rs) throws SQLException {
        return new Record(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getString("category"),
                rs.getInt("created_by")
        );
    }
}
