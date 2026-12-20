package com.ahmad.module9.tugas;

abstract public class BangunRuang {
  abstract double volume();

  abstract double luasPermukaan();

  double getLuasPermukaan() {
    return luasPermukaan();
  }

  double getVolume() {
    return volume();
  }
}
