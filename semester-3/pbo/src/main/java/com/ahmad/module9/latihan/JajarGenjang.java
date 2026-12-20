package com.ahmad.module9.latihan;

import com.ahmad.module9.MethodAbstract.MethodAbstract;

public class JajarGenjang extends MethodAbstract {
  int a = 3;
  int t = 5;

  @Override
  public int luas() {
    return a * t;
  }

  @Override
  public int keliling() {
    return 2 * (a * t);
  }
}
