package model;

import java.sql.Timestamp;

public class Distributor {

  private int idDistributor;
  private String namaDistributor;
  private String alamat;
  private String noTelp;
  private Timestamp createdAt;

  public Distributor() {
  }

  public Distributor(int idDistributor, String namaDistributor, String alamat, String noTelp, Timestamp createdAt) {
    this.idDistributor = idDistributor;
    this.namaDistributor = namaDistributor;
    this.alamat = alamat;
    this.noTelp = noTelp;
    this.createdAt = createdAt;
  }

  public int getIdDistributor() {
    return idDistributor;
  }

  public void setIdDistributor(int idDistributor) {
    this.idDistributor = idDistributor;
  }

  public String getNamaDistributor() {
    return namaDistributor;
  }

  public void setNamaDistributor(String namaDistributor) {
    this.namaDistributor = namaDistributor;
  }

  public String getAlamat() {
    return alamat;
  }

  public void setAlamat(String alamat) {
    this.alamat = alamat;
  }

  public String getNoTelp() {
    return noTelp;
  }

  public void setNoTelp(String noTelp) {
    this.noTelp = noTelp;
  }

  public Timestamp getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Timestamp createdAt) {
    this.createdAt = createdAt;
  }
}