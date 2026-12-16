package com.ahmad.module7;

public class Manager extends Karyawan {
  private float jamKerja = 7.5f;
  private String alamat;

  public float getJamKerja() {
    return jamKerja;
  }

  public void setJamKerja(float jamKerja) {
    this.jamKerja = jamKerja;
  }

  public String getAlamat() {
    return alamat;
  }

  public void setAlamat(String alamat) {
    this.alamat = alamat;
  }

  public float getTotalGaji() {
    return getGajiPokok() * 2;
  }
}
