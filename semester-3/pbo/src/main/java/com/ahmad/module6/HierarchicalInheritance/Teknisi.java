package com.ahmad.module6.HierarchicalInheritance;

import com.ahmad.module6.SingleInheritance.Pegawai;

public class Teknisi extends Pegawai {
  public static void main(String[] args) {
    double lemberPerJam = 50000;
    double gajiPerBulan;

    Pegawai pegawai = new Pegawai();
    gajiPerBulan = pegawai.gajiPokok + lemberPerJam;

    System.out.println(gajiPerBulan);
  }
}
