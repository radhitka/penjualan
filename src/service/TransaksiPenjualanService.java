package service;

import config.DatabaseConnection;
import dao.BarangDAO;
import dao.DetailTransaksiDAO;
import dao.TransaksiPenjualanDAO;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.Barang;
import model.DetailTransaksi;
import model.TransaksiPenjualan;

public class TransaksiPenjualanService {

  private final TransaksiPenjualanDAO transaksiPenjualanDAO;
  private final DetailTransaksiDAO detailTransaksiDAO;
  private final BarangDAO barangDAO;

  public TransaksiPenjualanService() {
    this.transaksiPenjualanDAO = new TransaksiPenjualanDAO();
    this.detailTransaksiDAO = new DetailTransaksiDAO();
    this.barangDAO = new BarangDAO();
  }

  public void tambahTransaksi(TransaksiPenjualan transaksi) throws SQLException {
    validateTransaksi(transaksi);
    transaksiPenjualanDAO.insert(transaksi);
  }

  public void tambahTransaksiDenganDetail(int idKonsumen, int idBarang, int jumlah) throws SQLException {
    DetailTransaksi detail = new DetailTransaksi();
    detail.setIdBarang(idBarang);
    detail.setJumlah(jumlah);
    tambahTransaksiDenganDetail(idKonsumen, List.of(detail));
  }

  public void tambahTransaksiDenganDetail(int idKonsumen, List<DetailTransaksi> detailList) throws SQLException {
    validateId(idKonsumen, "ID konsumen");

    if (detailList == null || detailList.isEmpty()) {
      throw new IllegalArgumentException("Detail transaksi tidak boleh kosong.");
    }

    try (Connection connection = DatabaseConnection.getConnection()) {
      connection.setAutoCommit(false);

      try {
        BigDecimal totalHarga = BigDecimal.ZERO;
        List<Barang> barangList = new ArrayList<>();

        for (DetailTransaksi detail : detailList) {
          validateDetailInput(detail);

          Barang barang = barangDAO.findById(connection, detail.getIdBarang());
          if (barang == null) {
            throw new IllegalArgumentException("Barang tidak ditemukan.");
          }

          if (barang.getStok() < detail.getJumlah()) {
            throw new IllegalArgumentException("Stok barang " + barang.getNamaBarang() + " tidak mencukupi.");
          }

          BigDecimal subtotal = barang.getHarga().multiply(BigDecimal.valueOf(detail.getJumlah()));
          detail.setHargaSatuan(barang.getHarga());
          detail.setSubtotal(subtotal);
          barangList.add(barang);
          totalHarga = totalHarga.add(subtotal);
        }

        TransaksiPenjualan transaksi = new TransaksiPenjualan();
        transaksi.setTanggalTransaksi(new Timestamp(System.currentTimeMillis()));
        transaksi.setIdKonsumen(idKonsumen);
        transaksi.setTotalHarga(totalHarga);

        int idTransaksi = transaksiPenjualanDAO.insertAndReturnId(connection, transaksi);

        for (int index = 0; index < detailList.size(); index++) {
          DetailTransaksi detail = detailList.get(index);
          Barang barang = barangList.get(index);

          detail.setIdTransaksi(idTransaksi);
          detailTransaksiDAO.insert(connection, detail);
          barangDAO.updateStok(connection, barang.getIdBarang(), barang.getStok() - detail.getJumlah());
        }

        connection.commit();
      } catch (SQLException | IllegalArgumentException exception) {
        connection.rollback();
        throw exception;
      } finally {
        connection.setAutoCommit(true);
      }
    }
  }

  public List<TransaksiPenjualan> getAllTransaksi() throws SQLException {
    return transaksiPenjualanDAO.findAll();
  }

  public TransaksiPenjualan getTransaksiById(int idTransaksi) throws SQLException {
    validateId(idTransaksi, "ID transaksi");
    return transaksiPenjualanDAO.findById(idTransaksi);
  }

  public void updateTransaksi(TransaksiPenjualan transaksi) throws SQLException {
    validateId(transaksi.getIdTransaksi(), "ID transaksi");
    validateTransaksi(transaksi);
    transaksiPenjualanDAO.update(transaksi);
  }

  public void deleteTransaksi(int idTransaksi) throws SQLException {
    validateId(idTransaksi, "ID transaksi");
    transaksiPenjualanDAO.delete(idTransaksi);
  }

  private void validateTransaksi(TransaksiPenjualan transaksi) {
    if (transaksi == null) {
      throw new IllegalArgumentException("Data transaksi tidak boleh null.");
    }

    if (transaksi.getTanggalTransaksi() == null) {
      throw new IllegalArgumentException("Tanggal transaksi wajib diisi.");
    }

    if (transaksi.getIdKonsumen() <= 0) {
      throw new IllegalArgumentException("ID konsumen harus lebih besar dari 0.");
    }

    if (transaksi.getTotalHarga() == null || transaksi.getTotalHarga().compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Total harga tidak valid.");
    }
  }

  private void validateDetailInput(DetailTransaksi detail) {
    if (detail == null) {
      throw new IllegalArgumentException("Item transaksi tidak boleh null.");
    }

    validateId(detail.getIdBarang(), "ID barang");

    if (detail.getJumlah() <= 0) {
      throw new IllegalArgumentException("Jumlah barang harus lebih besar dari 0.");
    }
  }

  private void validateId(int id, String fieldName) {
    if (id <= 0) {
      throw new IllegalArgumentException(fieldName + " harus lebih besar dari 0.");
    }
  }
}