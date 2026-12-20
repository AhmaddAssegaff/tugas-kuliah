package com.ahmad.module9.tugas;

public class PrismaSegitiga extends BangunRuang {
  int alas = 2;
  int tinggiSegitiga = 10;
  int tinggiPrisma = 5;

  @Override
  double volume() {
    return (0.5 * alas * tinggiSegitiga) * tinggiPrisma;
  }

  @Override
  double luasPermukaan() {
    double sisiMiring = Math.sqrt(Math.pow(alas / 2, 2) + Math.pow(tinggiSegitiga, 2));
    return (alas * tinggiSegitiga) + (3 * sisiMiring * tinggiPrisma);
  }

}
