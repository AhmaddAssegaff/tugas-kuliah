package com.ahmad.module6.Latihan;

public class Pesawat extends Kendaraan {
  private String jenisMesin;

  @Override
  public void info() {
    super.info();
    System.out.println(getJenisMesin());
  }

  public String getJenisMesin() {
    return jenisMesin;
  }

  public void setJenisMesin(String jenisMesin) {
    this.jenisMesin = jenisMesin;
  }

}
