package com.ahmad.module7;

public class KaryawanDemo {
  public static void main(String[] args) {
    Karyawan k1 = new Karyawan();

    k1.setNama("Karyawan Ahmad");
    k1.setGajiPokok(100);
    k1.setUsia(20);

    System.out.println(k1.getNama());
    System.out.println(k1.getGajiPokok());
    System.out.println(k1.getUsia());
  }
}
