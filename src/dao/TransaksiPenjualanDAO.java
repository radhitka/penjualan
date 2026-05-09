package dao;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.TransaksiPenjualan;

public class TransaksiPenjualanDAO {

  public void insert(TransaksiPenjualan transaksi) throws SQLException {
    String sql = "INSERT INTO transaksi_penjualan (tanggal_transaksi, id_konsumen, total_harga) VALUES (?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setTimestamp(1, transaksi.getTanggalTransaksi());
      statement.setInt(2, transaksi.getIdKonsumen());
      statement.setBigDecimal(3, transaksi.getTotalHarga());
      statement.executeUpdate();
    }
  }

  public int insertAndReturnId(Connection connection, TransaksiPenjualan transaksi) throws SQLException {
    String sql = "INSERT INTO transaksi_penjualan (tanggal_transaksi, id_konsumen, total_harga) VALUES (?, ?, ?)";

    try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      statement.setTimestamp(1, transaksi.getTanggalTransaksi());
      statement.setInt(2, transaksi.getIdKonsumen());
      statement.setBigDecimal(3, transaksi.getTotalHarga());
      statement.executeUpdate();

      try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
        if (generatedKeys.next()) {
          return generatedKeys.getInt(1);
        }
      }
    }

    throw new SQLException("Gagal mendapatkan ID transaksi yang baru dibuat.");
  }

  public List<TransaksiPenjualan> findAll() throws SQLException {
    List<TransaksiPenjualan> transaksiList = new ArrayList<>();
    String sql = "SELECT tp.*, k.nama_konsumen "
        + "FROM transaksi_penjualan tp "
        + "LEFT JOIN konsumen k ON k.id_konsumen = tp.id_konsumen "
        + "ORDER BY tp.id_transaksi";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
      while (resultSet.next()) {
        transaksiList.add(mapResultSet(resultSet));
      }
    }

    return transaksiList;
  }

  public TransaksiPenjualan findById(int idTransaksi) throws SQLException {
    String sql = "SELECT * FROM transaksi_penjualan WHERE id_transaksi = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idTransaksi);

      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          return mapResultSet(resultSet);
        }
      }
    }

    return null;
  }

  public void update(TransaksiPenjualan transaksi) throws SQLException {
    String sql = "UPDATE transaksi_penjualan SET tanggal_transaksi = ?, id_konsumen = ?, total_harga = ? WHERE id_transaksi = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setTimestamp(1, transaksi.getTanggalTransaksi());
      statement.setInt(2, transaksi.getIdKonsumen());
      statement.setBigDecimal(3, transaksi.getTotalHarga());
      statement.setInt(4, transaksi.getIdTransaksi());
      statement.executeUpdate();
    }
  }

  public void delete(int idTransaksi) throws SQLException {
    String sql = "DELETE FROM transaksi_penjualan WHERE id_transaksi = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idTransaksi);
      statement.executeUpdate();
    }
  }

  private TransaksiPenjualan mapResultSet(ResultSet resultSet) throws SQLException {
    TransaksiPenjualan transaksi = new TransaksiPenjualan();
    transaksi.setIdTransaksi(resultSet.getInt("id_transaksi"));
    transaksi.setTanggalTransaksi(resultSet.getTimestamp("tanggal_transaksi"));
    transaksi.setIdKonsumen(resultSet.getInt("id_konsumen"));
    transaksi.setNamaKonsumen(resultSet.getString("nama_konsumen"));
    transaksi.setTotalHarga(resultSet.getBigDecimal("total_harga"));
    transaksi.setCreatedAt(resultSet.getTimestamp("created_at"));
    return transaksi;
  }
}