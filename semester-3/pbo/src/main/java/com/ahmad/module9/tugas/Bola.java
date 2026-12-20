package com.ahmad.module9.tugas;

public class Bola extends BangunRuang {
  int jariJari = 3;

  @Override
  double volume() {
    return (4.0 / 3.0) * Math.PI * Math.pow(jariJari, 3);
  }

  @Override
  double luasPermukaan() {
    return 4 * Math.PI * Math.pow(jariJari, 2);
  }
}
