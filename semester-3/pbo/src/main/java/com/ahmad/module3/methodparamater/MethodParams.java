package com.ahmad.module3.methodparamater;

public class MethodParams {
  String nama;
  String nim;

  public String getNama() {
    return nama;
  }

  public String setNama(String nama) {
    return this.nama = nama;
  }

  public String getNim() {
    return nim;
  }

  public String setNim(String nim) {
    return this.nim = nim;
  }

  public static void main(String[] args) {
    MethodParams mp = new MethodParams();
    mp.setNama("Ahmad");
    mp.setNim("L2002400");

    System.out.println(mp.nama);
    System.out.println(mp.nim);
  }
}
