package dao;

import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.DetailTransaksi;

public class DetailTransaksiDAO {

  public void insert(DetailTransaksi detail) throws SQLException {
    String sql = "INSERT INTO detail_transaksi (id_transaksi, id_barang, jumlah, harga_satuan, subtotal) VALUES (?, ?, ?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, detail.getIdTransaksi());
      statement.setInt(2, detail.getIdBarang());
      statement.setInt(3, detail.getJumlah());
      statement.setBigDecimal(4, detail.getHargaSatuan());
      statement.setBigDecimal(5, detail.getSubtotal());
      statement.executeUpdate();
    }
  }

  public void insert(Connection connection, DetailTransaksi detail) throws SQLException {
    String sql = "INSERT INTO detail_transaksi (id_transaksi, id_barang, jumlah, harga_satuan, subtotal) VALUES (?, ?, ?, ?, ?)";

    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, detail.getIdTransaksi());
      statement.setInt(2, detail.getIdBarang());
      statement.setInt(3, detail.getJumlah());
      statement.setBigDecimal(4, detail.getHargaSatuan());
      statement.setBigDecimal(5, detail.getSubtotal());
      statement.executeUpdate();
    }
  }

  public List<DetailTransaksi> findAll() throws SQLException {
    List<DetailTransaksi> detailList = new ArrayList<>();
    String sql = "SELECT * FROM detail_transaksi ORDER BY id_detail";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
      while (resultSet.next()) {
        detailList.add(mapResultSet(resultSet));
      }
    }

    return detailList;
  }

  public List<DetailTransaksi> findByTransaksiId(int idTransaksi) throws SQLException {
    List<DetailTransaksi> detailList = new ArrayList<>();
    String sql = "SELECT * FROM detail_transaksi WHERE id_transaksi = ? ORDER BY id_detail";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idTransaksi);

      try (ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
          detailList.add(mapResultSet(resultSet));
        }
      }
    }

    return detailList;
  }

  public void update(DetailTransaksi detail) throws SQLException {
    String sql = "UPDATE detail_transaksi SET id_transaksi = ?, id_barang = ?, jumlah = ?, harga_satuan = ?, subtotal = ? WHERE id_detail = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, detail.getIdTransaksi());
      statement.setInt(2, detail.getIdBarang());
      statement.setInt(3, detail.getJumlah());
      statement.setBigDecimal(4, detail.getHargaSatuan());
      statement.setBigDecimal(5, detail.getSubtotal());
      statement.setInt(6, detail.getIdDetail());
      statement.executeUpdate();
    }
  }

  public void delete(int idDetail) throws SQLException {
    String sql = "DELETE FROM detail_transaksi WHERE id_detail = ?";

    try (Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, idDetail);
      statement.executeUpdate();
    }
  }

  private DetailTransaksi mapResultSet(ResultSet resultSet) throws SQLException {
    DetailTransaksi detail = new DetailTransaksi();
    detail.setIdDetail(resultSet.getInt("id_detail"));
    detail.setIdTransaksi(resultSet.getInt("id_transaksi"));
    detail.setIdBarang(resultSet.getInt("id_barang"));
    detail.setJumlah(resultSet.getInt("jumlah"));
    detail.setHargaSatuan(resultSet.getBigDecimal("harga_satuan"));
    detail.setSubtotal(resultSet.getBigDecimal("subtotal"));
    return detail;
  }
}