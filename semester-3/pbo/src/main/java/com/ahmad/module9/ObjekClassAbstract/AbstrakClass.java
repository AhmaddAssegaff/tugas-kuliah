package com.ahmad.module9.ObjekClassAbstract;

abstract public class AbstrakClass {
  int a, b, c;

  public AbstrakClass(int a, int b, int c) {
    this.a = a;
    this.b = b;
    this.c = c;
  }

  public int kali() {
    return a * b * c;
  }
}
