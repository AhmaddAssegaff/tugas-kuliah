package com.ahmad.module9.tugas;

public class Kubus extends BangunRuang {
  int sisi =4 ;

  @Override
  double volume() {
    return Math.pow(sisi, 3);
  }

  @Override
  double luasPermukaan() {
    return 6 * Math.pow(sisi, 2);
  }
}
