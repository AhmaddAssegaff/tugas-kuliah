package com.ahmad.module6.Tugas;

public class SegiTigaSamaSisi extends SegiTiga {
  private double sisi;

  public SegiTigaSamaSisi(double sisi) {
    super(sisi);
    this.sisi = sisi;
  }

  @Override
  public void hitungKeliling() {
    keliling = 3 * sisi;
  }

  @Override
  public double hitungLuas() {
    luas = (Math.sqrt(3) / 4) * sisi * sisi;
    return luas;
  }
}
