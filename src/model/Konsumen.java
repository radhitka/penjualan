package model;

import java.sql.Timestamp;

public class Konsumen {

  private int idKonsumen;
  private String namaKonsumen;
  private String alamat;
  private String noTelp;
  private Timestamp createdAt;

  public Konsumen() {
  }

  public Konsumen(int idKonsumen, String namaKonsumen, String alamat, String noTelp, Timestamp createdAt) {
    this.idKonsumen = idKonsumen;
    this.namaKonsumen = namaKonsumen;
    this.alamat = alamat;
    this.noTelp = noTelp;
    this.createdAt = createdAt;
  }

  public int getIdKonsumen() {
    return idKonsumen;
  }

  public void setIdKonsumen(int idKonsumen) {
    this.idKonsumen = idKonsumen;
  }

  public String getNamaKonsumen() {
    return namaKonsumen;
  }

  public void setNamaKonsumen(String namaKonsumen) {
    this.namaKonsumen = namaKonsumen;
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