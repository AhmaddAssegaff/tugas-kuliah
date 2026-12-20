package com.ahmad.module11;

public class NestedClass {
  String nama = "Ahmad";
  String nim = "L200250034";

  public void printNama() {
    System.out.println(nama + "" + nim);
  }

  static class StaticNestedClass {
    static String jurusan = "Teknik informatika";

    static void cetakNama(NestedClass nc) {
      nc.printNama();
      System.out.println(jurusan);
    }
  }

  public static void main(String[] args) {
    NestedClass nc = new NestedClass();

    NestedClass.StaticNestedClass.cetakNama(nc);
  }
}
