package service;

import dao.DistributorDAO;
import java.sql.SQLException;
import java.util.List;
import model.Distributor;

public class DistributorService {

  private final DistributorDAO distributorDAO;

  public DistributorService() {
    this.distributorDAO = new DistributorDAO();
  }

  public void tambahDistributor(Distributor distributor) throws SQLException {
    validateDistributor(distributor);
    distributorDAO.insert(distributor);
  }

  public List<Distributor> getAllDistributor() throws SQLException {
    return distributorDAO.findAll();
  }

  public Distributor getDistributorById(int idDistributor) throws SQLException {
    validateId(idDistributor, "ID distributor");
    return distributorDAO.findById(idDistributor);
  }

  public void updateDistributor(Distributor distributor) throws SQLException {
    validateId(distributor.getIdDistributor(), "ID distributor");
    validateDistributor(distributor);
    distributorDAO.update(distributor);
  }

  public void deleteDistributor(int idDistributor) throws SQLException {
    validateId(idDistributor, "ID distributor");
    distributorDAO.delete(idDistributor);
  }

  private void validateDistributor(Distributor distributor) {
    if (distributor == null) {
      throw new IllegalArgumentException("Data distributor tidak boleh null.");
    }

    if (isBlank(distributor.getNamaDistributor())) {
      throw new IllegalArgumentException("Nama distributor wajib diisi.");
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