package com.ahmad.module5.lat2;

public class ParamConstructor {
  String nama, nim;
  int semester;

  public ParamConstructor(String nama, String nim, int semester) {
    this.nama = nama;
    this.nim = nim;
    this.semester = semester;
  }

  public void info() {
    System.out.println("Nama " + this.nama);
    System.out.println("nim " + this.nim);
    System.out.println("semester " + this.semester);
  }
}
