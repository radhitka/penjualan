package service;

import dao.KonsumenDAO;
import java.sql.SQLException;
import java.util.List;
import model.Konsumen;

public class KonsumenService {

  private final KonsumenDAO konsumenDAO;

  public KonsumenService() {
    this.konsumenDAO = new KonsumenDAO();
  }

  public void tambahKonsumen(Konsumen konsumen) throws SQLException {
    validateKonsumen(konsumen);
    konsumenDAO.insert(konsumen);
  }

  public List<Konsumen> getAllKonsumen() throws SQLException {
    return konsumenDAO.findAll();
  }

  public Konsumen getKonsumenById(int idKonsumen) throws SQLException {
    validateId(idKonsumen, "ID konsumen");
    return konsumenDAO.findById(idKonsumen);
  }

  public void updateKonsumen(Konsumen konsumen) throws SQLException {
    validateId(konsumen.getIdKonsumen(), "ID konsumen");
    validateKonsumen(konsumen);
    konsumenDAO.update(konsumen);
  }

  public void deleteKonsumen(int idKonsumen) throws SQLException {
    validateId(idKonsumen, "ID konsumen");
    konsumenDAO.delete(idKonsumen);
  }

  private void validateKonsumen(Konsumen konsumen) {
    if (konsumen == null) {
      throw new IllegalArgumentException("Data konsumen tidak boleh null.");
    }

    if (isBlank(konsumen.getNamaKonsumen())) {
      throw new IllegalArgumentException("Nama konsumen wajib diisi.");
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