package model;

import java.math.BigDecimal;

public class DetailTransaksi {

  private int idDetail;
  private int idTransaksi;
  private int idBarang;
  private int jumlah;
  private BigDecimal hargaSatuan;
  private BigDecimal subtotal;

  public DetailTransaksi() {
  }

  public DetailTransaksi(int idDetail, int idTransaksi, int idBarang, int jumlah, BigDecimal hargaSatuan,
      BigDecimal subtotal) {
    this.idDetail = idDetail;
    this.idTransaksi = idTransaksi;
    this.idBarang = idBarang;
    this.jumlah = jumlah;
    this.hargaSatuan = hargaSatuan;
    this.subtotal = subtotal;
  }

  public int getIdDetail() {
    return idDetail;
  }

  public void setIdDetail(int idDetail) {
    this.idDetail = idDetail;
  }

  public int getIdTransaksi() {
    return idTransaksi;
  }

  public void setIdTransaksi(int idTransaksi) {
    this.idTransaksi = idTransaksi;
  }

  public int getIdBarang() {
    return idBarang;
  }

  public void setIdBarang(int idBarang) {
    this.idBarang = idBarang;
  }

  public int getJumlah() {
    return jumlah;
  }

  public void setJumlah(int jumlah) {
    this.jumlah = jumlah;
  }

  public BigDecimal getHargaSatuan() {
    return hargaSatuan;
  }

  public void setHargaSatuan(BigDecimal hargaSatuan) {
    this.hargaSatuan = hargaSatuan;
  }

  public BigDecimal getSubtotal() {
    return subtotal;
  }

  public void setSubtotal(BigDecimal subtotal) {
    this.subtotal = subtotal;
  }
}