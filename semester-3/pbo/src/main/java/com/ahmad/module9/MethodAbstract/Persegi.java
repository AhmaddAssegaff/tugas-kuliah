package com.ahmad.module9.MethodAbstract;

public class Persegi extends MethodAbstract {
  int sisi = 5;

  @Override
  public int luas() {
    return sisi * sisi;
  }

  @Override
  public int keliling() {
    return 4 * sisi;
  }
}
