package com.ahmad.module9.MethodAbstract;

abstract public class MethodAbstract {
  public abstract int luas();

  public abstract int keliling();

  public int getLuas() {
    return luas();
  }

  public int getKell() {
    return keliling();
  }
}
