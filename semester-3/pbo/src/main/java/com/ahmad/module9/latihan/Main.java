package com.ahmad.module9.latihan;

public class Main {
  public static void main(String[] args) {
    Segitiga segitiga = new Segitiga();
    JajarGenjang jg = new JajarGenjang();
    Lingkaran Lingaran = new Lingkaran();
    PersegiPanjang pp = new PersegiPanjang();

    System.out.println("Luas Segitiga: " + segitiga.getLuas());
    System.out.println("Keliling Segitiga: " + segitiga.getKell());

    System.out.println("Luas JajarGenjang: " + jg.getLuas());
    System.out.println("Keliling JajarGenjang: " + jg.getKell());

    System.out.println("Luas Lingaran: " + Lingaran.getLuas());
    System.out.println("Keliling Lingaran: " + Lingaran.getKell());

    System.out.println("Luas PersegiPanjang: " + pp.getLuas());
    System.out.println("Keliling PersegiPanjang: " + pp.getKell());
  }
}
