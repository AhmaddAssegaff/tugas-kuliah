package com.ahmad.module6.Tugas;

public class SegiTigaSamaKaki extends SegiTiga {
  private double sisiMiring;

  public SegiTigaSamaKaki(double alas, double sisiMiring) {
    super(alas);
    this.sisiMiring = sisiMiring;
  }

  @Override
  public void hitungKeliling() {
    keliling = alas + (2 * sisiMiring);
  }

  @Override
  public double hitungLuas() {
    double tinggi = Math.sqrt(
        (sisiMiring * sisiMiring) - (alas * alas / 4));

    luas = 0.5 * alas * tinggi;
    return luas;
  }
}
