package dao;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Barang;

public class BarangDAO {

  public void insert(Barang barang) throws SQLException {
    String sql = "INSERT INTO barang (nama_barang, harga, stok, id_distributor) VALUES (?, ?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, barang.getNamaBarang());
      statement.setBigDecimal(2, barang.getHarga());
      statement.setInt(3, barang.getStok());
      statement.setInt(4, barang.getIdDistributor());
      statement.executeUpdate();
    }
  }

  public Barang findById(Connection connection, int idBarang) throws SQLException {
    String sql = "SELECT * FROM barang WHERE id_barang = ?";

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idBarang);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          return mapResultSet(resultSet);
        }
      }
    }

    return null;
  }

  public List<Barang> findAll() throws SQLException {
    List<Barang> barangList = new ArrayList<>();
    String sql = "SELECT * FROM barang ORDER BY id_barang";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
      while (resultSet.next()) {
        barangList.add(mapResultSet(resultSet));
      }
    }

    return barangList;
  }

  public Barang findById(int idBarang) throws SQLException {
    String sql = "SELECT * FROM barang WHERE id_barang = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idBarang);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          return mapResultSet(resultSet);
        }
      }
    }

    return null;
  }

  public void update(Barang barang) throws SQLException {
    String sql = "UPDATE barang SET nama_barang = ?, harga = ?, stok = ?, id_distributor = ? WHERE id_barang = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, barang.getNamaBarang());
      statement.setBigDecimal(2, barang.getHarga());
      statement.setInt(3, barang.getStok());
      statement.setInt(4, barang.getIdDistributor());
      statement.setInt(5, barang.getIdBarang());
      statement.executeUpdate();
    }
  }

  public void delete(int idBarang) throws SQLException {
    String sql = "DELETE FROM barang WHERE id_barang = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idBarang);
      statement.executeUpdate();
    }
  }

  public void updateStok(Connection connection, int idBarang, int stokBaru) throws SQLException {
    String sql = "UPDATE barang SET stok = ? WHERE id_barang = ?";

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, stokBaru);
      statement.setInt(2, idBarang);
      statement.executeUpdate();
    }
  }

  private Barang mapResultSet(ResultSet resultSet) throws SQLException {
    Barang barang = new Barang();
    barang.setIdBarang(resultSet.getInt("id_barang"));
    barang.setNamaBarang(resultSet.getString("nama_barang"));
    barang.setHarga(resultSet.getBigDecimal("harga"));
    barang.setStok(resultSet.getInt("stok"));
    barang.setIdDistributor(resultSet.getInt("id_distributor"));
    barang.setCreatedAt(resultSet.getTimestamp("created_at"));
    return barang;
  }
}