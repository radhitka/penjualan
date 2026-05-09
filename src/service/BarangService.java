package service;

import dao.BarangDAO;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import model.Barang;

public class BarangService {

  private final BarangDAO barangDAO;

  public BarangService() {
    this.barangDAO = new BarangDAO();
  }

  public void tambahBarang(Barang barang) throws SQLException {
    validateBarang(barang);
    barangDAO.insert(barang);
  }

  public List<Barang> getAllBarang() throws SQLException {
    return barangDAO.findAll();
  }

  public Barang getBarangById(int idBarang) throws SQLException {
    validateId(idBarang, "ID barang");
    return barangDAO.findById(idBarang);
  }

  public void updateBarang(Barang barang) throws SQLException {
    validateId(barang.getIdBarang(), "ID barang");
    validateBarang(barang);
    barangDAO.update(barang);
  }

  public void deleteBarang(int idBarang) throws SQLException {
    validateId(idBarang, "ID barang");
    barangDAO.delete(idBarang);
  }

  private void validateBarang(Barang barang) {
    if (barang == null) {
      throw new IllegalArgumentException("Data barang tidak boleh null.");
    }

    if (isBlank(barang.getNamaBarang())) {
      throw new IllegalArgumentException("Nama barang wajib diisi.");
    }

    if (barang.getHarga() == null || barang.getHarga().compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Harga barang tidak valid.");
    }

    if (barang.getStok() < 0) {
      throw new IllegalArgumentException("Stok barang tidak boleh negatif.");
    }

    if (barang.getIdDistributor() <= 0) {
      throw new IllegalArgumentException("ID distributor harus lebih besar dari 0.");
    }
  }

  private void validateId(int id, String fieldName) {
    if (id <= 0) {
      throw new IllegalArgumentException(fieldName + " harus lebih besar dari 0.");
    }
  }

  private boolean isBlank(String value) {
    return value == null || value.trim().isEmpty();
  }
}