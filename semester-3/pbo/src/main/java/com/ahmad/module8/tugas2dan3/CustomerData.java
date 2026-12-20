package com.ahmad.module8.tugas2dan3;

import java.util.Date;

public class CustomerData {
  String nama;
  String alamat;
  Date tanggalLahir;
  String pekerjaan;
  int gaji;

  public CustomerData() {
  }

  public CustomerData(String nama, String alamat, Date tanggalLahir, String pekerjaan, int gaji) {
    this.nama = nama;
    this.alamat = alamat;
    this.tanggalLahir = tanggalLahir;
    this.pekerjaan = pekerjaan;
    this.gaji = gaji;
  }

  public void info() {
    System.out.println("Nama         : " + nama);
    System.out.println("Alamat       : " + alamat);
    System.out.println("Tanggal Lahir: " + tanggalLahir);
    System.out.println("Pekerjaan    : " + pekerjaan);
    System.out.println("Gaji         : Rp" + gaji);
    System.out.println("------------------------------");
  }
}
