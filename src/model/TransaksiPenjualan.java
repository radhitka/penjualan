package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class TransaksiPenjualan {

  private int idTransaksi;
  private Timestamp tanggalTransaksi;
  private int idKonsumen;
  private String namaKonsumen;
  private BigDecimal totalHarga;
  private Timestamp createdAt;

  public TransaksiPenjualan() {
  }

  public TransaksiPenjualan(int idTransaksi, Timestamp tanggalTransaksi, int idKonsumen, BigDecimal totalHarga,
      Timestamp createdAt) {
    this.idTransaksi = idTransaksi;
    this.tanggalTransaksi = tanggalTransaksi;
    this.idKonsumen = idKonsumen;
    this.totalHarga = totalHarga;
    this.createdAt = createdAt;
  }

  public int getIdTransaksi() {
    return idTransaksi;
  }

  public void setIdTransaksi(int idTransaksi) {
    this.idTransaksi = idTransaksi;
  }

  public Timestamp getTanggalTransaksi() {
    return tanggalTransaksi;
  }

  public void setTanggalTransaksi(Timestamp tanggalTransaksi) {
    this.tanggalTransaksi = tanggalTransaksi;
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

  public BigDecimal getTotalHarga() {
    return totalHarga;
  }

  public void setTotalHarga(BigDecimal totalHarga) {
    this.totalHarga = totalHarga;
  }

  public Timestamp getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Timestamp createdAt) {
    this.createdAt = createdAt;
  }
}