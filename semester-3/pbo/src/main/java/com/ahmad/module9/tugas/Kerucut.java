package com.ahmad.module9.tugas;

public class Kerucut extends BangunRuang {
  double jariJari = 4;
  double tinggi = 4;

  @Override
  double volume() {
    return (1.0 / 3.0) * Math.PI * jariJari * jariJari * tinggi;
  }

  @Override
  double luasPermukaan() {
    double garisPelukis = Math.sqrt(jariJari * jariJari + tinggi * tinggi);
    return Math.PI * jariJari * (jariJari + garisPelukis);
  }
}
