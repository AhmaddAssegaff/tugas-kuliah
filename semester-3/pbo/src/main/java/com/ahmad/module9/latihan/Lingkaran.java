package com.ahmad.module9.latihan;

import com.ahmad.module9.MethodAbstract.MethodAbstract;

public class Lingkaran extends MethodAbstract {
  int jariJari = 7;

  @Override
  public int luas() {
    return (int) (Math.PI * jariJari * jariJari);
  }

  @Override
  public int keliling() {
    return (int) (2 * Math.PI * jariJari);
  }
}
