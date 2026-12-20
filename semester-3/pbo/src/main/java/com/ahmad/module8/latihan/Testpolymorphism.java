package com.ahmad.module8.latihan;

public class Testpolymorphism {
  public static void main(String[] args) {
    Pet kucing = new Kucing();
    Pet anjing = new Anjing();

    kucing.beriNama("TOM");
    System.out.println(kucing.panggilNama());
    System.out.println(kucing.kesukaan());
    System.out.println(kucing.bersuara());

    anjing.beriNama("BULL");
    System.out.println(anjing.panggilNama());
    System.out.println(anjing.kesukaan());
    System.out.println(anjing.bersuara());
  }
}
