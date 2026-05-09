package dao;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Konsumen;

public class KonsumenDAO {

  public void insert(Konsumen konsumen) throws SQLException {
    String sql = "INSERT INTO konsumen (nama_konsumen, alamat, no_telp) VALUES (?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, konsumen.getNamaKonsumen());
      statement.setString(2, konsumen.getAlamat());
      statement.setString(3, konsumen.getNoTelp());
      statement.executeUpdate();
    }
  }

  public List<Konsumen> findAll() throws SQLException {
    List<Konsumen> konsumenList = new ArrayList<>();
    String sql = "SELECT * FROM konsumen ORDER BY id_konsumen";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
      while (resultSet.next()) {
        konsumenList.add(mapResultSet(resultSet));
      }
    }

    return konsumenList;
  }

  public Konsumen findById(int idKonsumen) throws SQLException {
    String sql = "SELECT * FROM konsumen WHERE id_konsumen = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idKonsumen);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          return mapResultSet(resultSet);
        }
      }
    }

    return null;
  }

  public void update(Konsumen konsumen) throws SQLException {
    String sql = "UPDATE konsumen SET nama_konsumen = ?, alamat = ?, no_telp = ? WHERE id_konsumen = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, konsumen.getNamaKonsumen());
      statement.setString(2, konsumen.getAlamat());
      statement.setString(3, konsumen.getNoTelp());
      statement.setInt(4, konsumen.getIdKonsumen());
      statement.executeUpdate();
    }
  }

  public void delete(int idKonsumen) throws SQLException {
    String sql = "DELETE FROM konsumen WHERE id_konsumen = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idKonsumen);
      statement.executeUpdate();
    }
  }

  private Konsumen mapResultSet(ResultSet resultSet) throws SQLException {
    Konsumen konsumen = new Konsumen();
    konsumen.setIdKonsumen(resultSet.getInt("id_konsumen"));
    konsumen.setNamaKonsumen(resultSet.getString("nama_konsumen"));
    konsumen.setAlamat(resultSet.getString("alamat"));
    konsumen.setNoTelp(resultSet.getString("no_telp"));
    konsumen.setCreatedAt(resultSet.getTimestamp("created_at"));
    return konsumen;
  }
}