package com.ahmad.module4.lat3;

public class PublicModifier {
  public int a = 10;
  public int b = 2;
  public int c = 9;

  public void kali() {
    int hasil = a * b * c;
    System.out.println("hasil kali " + +hasil);
  }

  public void tambah() {
    int hasil = a + b + c;
    System.out.println("hasil tambah " + +hasil);
  }

  public void bagi() {
    int hasil = a / b / c;
    System.out.println("hasil bagi " + +hasil);
  }

  public void kurang() {
    int hasil = a - b - c;
    System.out.println("hasil kurang " + +hasil);
  }

  public void rataRata() {
    int hasil = (a + b + c) / 3;
    System.out.println("hasil rata rata" + +hasil);
  }
}
