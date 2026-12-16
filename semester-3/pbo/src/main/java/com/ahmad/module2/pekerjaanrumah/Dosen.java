package com.ahmad.module2.pekerjaanrumah;

import java.util.Date;

public class Dosen {
  String nama;
  int nik;
  String pendidikan;
  Date tglLahir;

  public void setNama(String nama) {
    this.nama = nama;
  }

  public void setNik(int nik) {
    this.nik = nik;
  }

  public void setPendidikan(String pendidikan) {
    this.pendidikan = pendidikan;
  }

  public void setTglLahir(Date tglLahir) {
    this.tglLahir = tglLahir;
  }

  void printDosen() {
    System.out.println("nama :" + nama);
    System.out.println("nik" + nik);
    System.out.println("pendidik" + pendidikan);
    System.out.println("tglLahir" + tglLahir);
  }
}
