package com.ahmad.module;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaCRUD {

  public List<Mahasiswa> getAll() throws SQLException {
    List<Mahasiswa> mahasiswaList = new ArrayList<>();
    String sql = "SELECT nim, nama, jurusan FROM mahasiswa";

    try (Connection connection = Koneksi.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet resultSet = statement.executeQuery()) {

      while (resultSet.next()) {
        mahasiswaList.add(new Mahasiswa(
            resultSet.getString("nim"),
            resultSet.getString("nama"),
            resultSet.getString("jurusan")));
      }
    }

    return mahasiswaList;
  }

  public void insert(Mahasiswa mahasiswa) throws SQLException {
    String sql = "INSERT INTO mahasiswa (nim, nama, jurusan) VALUES (?, ?, ?)";

    try (Connection connection = Koneksi.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setString(1, mahasiswa.getNim());
      statement.setString(2, mahasiswa.getNama());
      statement.setString(3, mahasiswa.getJurusan());
      statement.executeUpdate();
    }
  }

  public void update(Mahasiswa mahasiswa) throws SQLException {
    String sql = "UPDATE mahasiswa SET nama = ?, jurusan = ? WHERE nim = ?";

    try (Connection connection = Koneksi.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setString(1, mahasiswa.getNama());
      statement.setString(2, mahasiswa.getJurusan());
      statement.setString(3, mahasiswa.getNim());
      statement.executeUpdate();
    }
  }

  public void delete(String nim) throws SQLException {
    String sql = "DELETE FROM mahasiswa WHERE nim = ?";

    try (Connection connection = Koneksi.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setString(1, nim);
      statement.executeUpdate();
    }
  }
}