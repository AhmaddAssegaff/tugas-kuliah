package com.ahmad.module3.pekerjaanrumah;

public class Nilai {
  int nilaiUTS, nilaiUAS, nilaiTugas;
  double hitung;

  public void hitung(int nilaiUTS, int nilaiUAS, int nilaiTugas) {
    this.nilaiTugas = nilaiTugas;
    this.nilaiUTS = nilaiUTS;
    this.nilaiUAS = nilaiUAS;

    this.hitung = (nilaiUTS + nilaiUAS + nilaiTugas) / 3;

  }

  public double getHasil() {
    return hitung;
  }

  public static void main() {
    Nilai nilai = new Nilai();

    nilai.hitung(100, 80, 70);
    System.out.println(nilai.getHasil());
  }
}
