package com.ahmad.module3.staticvar;

public class StaticAccessVar {
  public static void main(String[] args) {
    StaticVar.akreditasi = 'B';
    StaticVar sv = new StaticVar();

    sv.firstMethod();
    sv.secMethod();
  }
}
