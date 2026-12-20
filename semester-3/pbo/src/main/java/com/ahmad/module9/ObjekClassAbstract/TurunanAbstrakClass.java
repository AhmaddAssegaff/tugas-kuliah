package com.ahmad.module9.ObjekClassAbstract;

public class TurunanAbstrakClass extends AbstrakClass {
  int x;

  public TurunanAbstrakClass(int a, int b, int c) {
    super(a, b, c);
    this.x = a + b + c;
  }

  void printx() {
    System.out.println(this.x);
  }
}
