package com.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactDAO {

    public void insert(String nama, int nomor) throws SQLException {
        String sql = "INSERT INTO contacts (nama, nomor) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nama);
            pstmt.setString(2, String.valueOf(nomor));
            pstmt.executeUpdate();
        }
    }

    public List<Contact> getAll() throws SQLException {
        List<Contact> list = new ArrayList<>();
        String sql = "SELECT * FROM contacts";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Contact c = new Contact();
                c.setName(rs.getString("nama"));
                c.setNomorTelepon(rs.getInt("nomor"));
                list.add(c);
            }
        }
        return list;
    }

    public boolean delete(String nama) throws SQLException {
        String sql = "DELETE FROM contacts WHERE nama = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nama);
            return pstmt.executeUpdate() > 0;
        }
    }
    public boolean update(String nama, int nomorBaru) throws SQLException {
    String sql = "UPDATE contacts SET nomor = ? WHERE nama = ?";
    try (Connection conn = DatabaseConfig.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, String.valueOf(nomorBaru));
        pstmt.setString(2, nama);
        return pstmt.executeUpdate() > 0;
    }
}

}
