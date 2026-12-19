package com.ahmad.module6.Tugas;

public class Persegi extends BangunDatar {
  private double sisi;

  public Persegi(double sisi) {
    this.sisi = sisi;
  }

  @Override
  public void hitungKeliling() {
    keliling = 4 * sisi;
  }

  @Override
  public double hitungLuas() {
    luas = sisi * sisi;
    return luas;
  }
}
