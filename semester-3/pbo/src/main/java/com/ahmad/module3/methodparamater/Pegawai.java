package com.ahmad.module3.methodparamater;

public class Pegawai {
  String nama;
  int nip;
  double gaji;

  public void setPegawai(String nama, int nip, double gaji) {
    this.nama = nama;
    this.nip = nip;
    this.gaji = gaji;
  }

  public static void main(String[] args) {
    Pegawai pegawai1 = new Pegawai();
    Pegawai pegawai2 = new Pegawai();
    Pegawai pegawai3 = new Pegawai();
    Pegawai pegawai4 = new Pegawai();
    Pegawai pegawai5 = new Pegawai();

    pegawai1.setPegawai("nama1", 200, 123);
    pegawai2.setPegawai("nama2", 200, 123);
    pegawai3.setPegawai("nama3", 200, 123);
    pegawai4.setPegawai("nama4", 200, 123);
    pegawai5.setPegawai("nama5", 200, 123);
  }

}
