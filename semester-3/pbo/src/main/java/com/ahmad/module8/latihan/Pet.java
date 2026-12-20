package com.ahmad.module8.latihan;

public class Pet {
  private String nama;

  public void beriNama(String nama) {
    this.nama = nama;
  }

  public String panggilNama() {
    return this.nama;
  }

  public String perilaku() {
    return "Hewan Penurut";
  }

  public String kesukaan() {
    return "Menyukai ...";
  }

  public String bersuara() {
    return "suara hewan";
  }
}
