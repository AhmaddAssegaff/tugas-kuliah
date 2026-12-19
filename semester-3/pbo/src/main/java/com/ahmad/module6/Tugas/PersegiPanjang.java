package com.ahmad.module6.Tugas;

public class PersegiPanjang extends BangunDatar {
  private double panjang;
  private double lebar;

  public PersegiPanjang(double panjang, double lebar) {
    this.panjang = panjang;
    this.lebar = lebar;
  }

  @Override
  public void hitungKeliling() {
    keliling = 2 * (panjang + lebar);
  }

  @Override
  public double hitungLuas() {
    luas = panjang * lebar;
    return luas;
  }
}
