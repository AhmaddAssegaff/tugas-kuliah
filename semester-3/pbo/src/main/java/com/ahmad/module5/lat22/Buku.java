package com.ahmad.module5.lat22;

public class Buku {
  String namaPengarang;
  String judulBuku;
  int tahunTerbit;
  int cetakanKe;
  double hargaJual;

  public Buku(
      String namaPengarang,
      String judulBuku,
      int tahunTerbit,
      int cetakanKe,
      double hargaJual) {
    this.namaPengarang = namaPengarang;
    this.judulBuku = judulBuku;
    this.tahunTerbit = tahunTerbit;
    this.cetakanKe = cetakanKe;
    this.hargaJual = hargaJual;
  }

  public void info() {
    System.out.println("Nama Pengarang" + this.namaPengarang);
    System.out.println("Judul Buku " + this.judulBuku);
    System.out.println("tahun terbit" + this.tahunTerbit);
    System.out.println("cetakanKe" + this.cetakanKe);
    System.out.println("harga Jual" + this.hargaJual);
  }
}
