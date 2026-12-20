package com.ahmad.module9.latihan;

import com.ahmad.module9.MethodAbstract.MethodAbstract;

public class PersegiPanjang extends MethodAbstract {
  int panjang = 5;
  int lebar = 3;

  @Override
  public int luas() {
    return panjang * lebar;
  }

  @Override
  public int keliling() {
    return 2 * (panjang + lebar);
  }
}
