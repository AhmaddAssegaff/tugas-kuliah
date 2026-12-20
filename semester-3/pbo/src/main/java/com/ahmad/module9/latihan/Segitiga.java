package com.ahmad.module9.latihan;

import com.ahmad.module9.MethodAbstract.MethodAbstract;

public class Segitiga extends MethodAbstract {
  int alas = 5;
  int tinggi = 5;

  @Override
  public int luas() {
    return (alas * tinggi) / 2;
  }

  @Override
  public int keliling() {
    return 3 * alas;
  }
}
