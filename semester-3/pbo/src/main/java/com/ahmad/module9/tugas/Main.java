package com.ahmad.module9.tugas;

public class Main {
  public static void main(String[] args) {
    Kerucut kerucut = new Kerucut();
    Kubus kubus = new Kubus();
    Bola bola = new Bola();
    Balok balok = new Balok();
    PrismaSegitiga prismaSegitiga = new PrismaSegitiga();

    System.out.println("Kerucut volume:" + kerucut.getVolume());
    System.out.println("Kerucut Luas permukaan" + kerucut.getLuasPermukaan());

    System.out.println("Kubus volume:" + kubus.getVolume());
    System.out.println("Kubus Luas permukaan" + kubus.getLuasPermukaan());

    System.out.println("Bola volume:" + bola.getVolume());
    System.out.println("Bola Luas permukaan" + bola.getLuasPermukaan());

    System.out.println("Kubus volume:" + balok.getVolume());
    System.out.println("Kubus Luas permukaan" + balok.getLuasPermukaan());

    System.out.println("PrismaSegitiga volume:" + prismaSegitiga.getVolume());
    System.out.println("prismaSegitiga Luas permukaan" + prismaSegitiga.getLuasPermukaan());
  }
}
