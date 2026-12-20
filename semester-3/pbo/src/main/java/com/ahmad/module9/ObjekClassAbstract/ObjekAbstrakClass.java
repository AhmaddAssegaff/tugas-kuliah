package com.ahmad.module9.ObjekClassAbstract;

public class ObjekAbstrakClass {
  public static void main(String[] args) {
    // AbstrakClass ac = new AbstrakClass(2, 3, 4);
    TurunanAbstrakClass tac = new TurunanAbstrakClass(2, 3, 2);

    tac.printx();
    System.out.println(tac.kali());
  }
}
