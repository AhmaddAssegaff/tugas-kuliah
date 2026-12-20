package com.ahmad.module9.tugas;

public class Balok extends BangunRuang {
  private double panjang = 1;
  private double lebar = 2;
  private double tinggi = 4;

  @Override
  double volume() {
    return panjang * lebar * tinggi;
  }

  @Override
  double luasPermukaan() {
    return 2 * (panjang * lebar + panjang * tinggi + lebar * tinggi);
  }
}
