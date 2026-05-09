package dao;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Distributor;

public class DistributorDAO {

  public void insert(Distributor distributor) throws SQLException {
    String sql = "INSERT INTO distributor (nama_distributor, alamat, no_telp) VALUES (?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, distributor.getNamaDistributor());
      statement.setString(2, distributor.getAlamat());
      statement.setString(3, distributor.getNoTelp());
      statement.executeUpdate();
    }
  }

  public List<Distributor> findAll() throws SQLException {
    List<Distributor> distributorList = new ArrayList<>();
    String sql = "SELECT * FROM distributor ORDER BY id_distributor";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
      while (resultSet.next()) {
        distributorList.add(mapResultSet(resultSet));
      }
    }

    return distributorList;
  }

  public Distributor findById(int idDistributor) throws SQLException {
    String sql = "SELECT * FROM distributor WHERE id_distributor = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idDistributor);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          return mapResultSet(resultSet);
        }
      }
    }

    return null;
  }

  public void update(Distributor distributor) throws SQLException {
    String sql = "UPDATE distributor SET nama_distributor = ?, alamat = ?, no_telp = ? WHERE id_distributor = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, distributor.getNamaDistributor());
      statement.setString(2, distributor.getAlamat());
      statement.setString(3, distributor.getNoTelp());
      statement.setInt(4, distributor.getIdDistributor());
      statement.executeUpdate();
    }
  }

  public void delete(int idDistributor) throws SQLException {
    String sql = "DELETE FROM distributor WHERE id_distributor = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idDistributor);
      statement.executeUpdate();
    }
  }

  private Distributor mapResultSet(ResultSet resultSet) throws SQLException {
    Distributor distributor = new Distributor();
    distributor.setIdDistributor(resultSet.getInt("id_distributor"));
    distributor.setNamaDistributor(resultSet.getString("nama_distributor"));
    distributor.setAlamat(resultSet.getString("alamat"));
    distributor.setNoTelp(resultSet.getString("no_telp"));
    distributor.setCreatedAt(resultSet.getTimestamp("created_at"));
    return distributor;
  }
}