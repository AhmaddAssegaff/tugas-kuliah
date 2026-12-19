package com.ahmad.module6.SingleInheritance;

public class Programmer extends Pegawai {
  public static void main(String[] args) {
    double lemberPerJam = 20000;
    double gajiPerBulan;

    Pegawai pegawai = new Pegawai();
    gajiPerBulan = pegawai.gajiPokok + lemberPerJam;

    System.out.println(gajiPerBulan);
  }
}
