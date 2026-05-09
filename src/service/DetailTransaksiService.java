package service;

import dao.DetailTransaksiDAO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import model.DetailTransaksi;

public class DetailTransaksiService {

  private final DetailTransaksiDAO detailTransaksiDAO;

  public DetailTransaksiService() {
    this.detailTransaksiDAO = new DetailTransaksiDAO();
  }

  public void tambahDetailTransaksi(DetailTransaksi detail) throws SQLException {
    validateDetail(detail);
    detailTransaksiDAO.insert(detail);
  }

  public List<DetailTransaksi> getAllDetailTransaksi() throws SQLException {
    return detailTransaksiDAO.findAll();
  }

  public List<DetailTransaksi> getDetailByTransaksiId(int idTransaksi) throws SQLException {
    validateId(idTransaksi, "ID transaksi");
    return detailTransaksiDAO.findByTransaksiId(idTransaksi);
  }

  public void updateDetailTransaksi(DetailTransaksi detail) throws SQLException {
    validateId(detail.getIdDetail(), "ID detail transaksi");
    validateDetail(detail);
    detailTransaksiDAO.update(detail);
  }

  public void deleteDetailTransaksi(int idDetail) throws SQLException {
    validateId(idDetail, "ID detail transaksi");
    detailTransaksiDAO.delete(idDetail);
  }

  private void validateDetail(DetailTransaksi detail) {
    if (detail == null) {
      throw new IllegalArgumentException("Data detail transaksi tidak boleh null.");
    }

    if (detail.getIdTransaksi() <= 0) {
      throw new IllegalArgumentException("ID transaksi harus lebih besar dari 0.");
    }

    if (detail.getIdBarang() <= 0) {
      throw new IllegalArgumentException("ID barang harus lebih besar dari 0.");
    }

    if (detail.getJumlah() <= 0) {
      throw new IllegalArgumentException("Jumlah barang harus lebih besar dari 0.");
    }

    if (detail.getHargaSatuan() == null || detail.getHargaSatuan().compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Harga satuan tidak valid.");
    }

    if (detail.getSubtotal() == null || detail.getSubtotal().compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Subtotal tidak valid.");
    }
  }

  private void validateId(int id, String fieldName) {
    if (id <= 0) {
      throw new IllegalArgumentException(fieldName + " harus lebih besar dari 0.");
    }
  }
}