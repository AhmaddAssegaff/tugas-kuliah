package com.ahmad.module6.Latihan;

public class Main {
  public static void main(String[] args) {
    Pesawat pesawat = new Pesawat();

    pesawat.merk = "garuda";
    pesawat.kecepatanMaks = 500;
    pesawat.warna = "putih";

    pesawat.setJenisMesin("jenisMesinPesawat");
    pesawat.info();

    Mobil mobil = new Mobil();
    mobil.kecepatanMaks = 120;
    mobil.merk = "toyota";
    mobil.warna = "putih";

    mobil.setJenisMesin("jenisMesinMobil");

    mobil.info();
  }
}
