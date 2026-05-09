package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Barang {

  private int idBarang;
  private String namaBarang;
  private BigDecimal harga;
  private int stok;
  private int idDistributor;
  private Timestamp createdAt;

  public Barang() {
  }

  public Barang(int idBarang, String namaBarang, BigDecimal harga, int stok, int idDistributor, Timestamp createdAt) {
    this.idBarang = idBarang;
    this.namaBarang = namaBarang;
    this.harga = harga;
    this.stok = stok;
    this.idDistributor = idDistributor;
    this.createdAt = createdAt;
  }

  public int getIdBarang() {
    return idBarang;
  }

  public void setIdBarang(int idBarang) {
    this.idBarang = idBarang;
  }

  public String getNamaBarang() {
    return namaBarang;
  }

  public void setNamaBarang(String namaBarang) {
    this.namaBarang = namaBarang;
  }

  public BigDecimal getHarga() {
    return harga;
  }

  public void setHarga(BigDecimal harga) {
    this.harga = harga;
  }

  public int getStok() {
    return stok;
  }

  public void setStok(int stok) {
    this.stok = stok;
  }

  public int getIdDistributor() {
    return idDistributor;
  }

  public void setIdDistributor(int idDistributor) {
    this.idDistributor = idDistributor;
  }

  public Timestamp getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Timestamp createdAt) {
    this.createdAt = createdAt;
  }
}