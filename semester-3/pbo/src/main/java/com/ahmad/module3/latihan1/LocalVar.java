package com.ahmad.module3.latihan1;

public class LocalVar {
  public static void hitungUsia() {
    int usia = 0;
    int tahunSekarang = 2026;
    int tahunLahir = 2006;

    usia = tahunSekarang - tahunLahir;
    System.out.println("umur saya adalah" + usia);
  }

  public static void hitungBeratBadan() {
    int beratBadan = 0;
    int beratLahir = 3;
    int umur = 20;

    beratBadan = beratLahir + (umur / 2);

    System.out.println(beratBadan);
  }

  public static void main(String[] args) {
    hitungUsia();
    hitungUsia();
  }
}
