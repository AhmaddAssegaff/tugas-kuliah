package com.ahmad.module8.tugas4;

public class Main {
  public static void main(String[] args) {
    Bank bankUmum = new BankUmum();
    Bank bankPribadi = new BankPribadi();
    Bank bankPasar = new BankPasar();
    Bank bankSyariah = new BankSyariah();

    bankUmum.setBunga(5);
    bankPribadi.setBunga(3);
    bankPasar.setBunga(4);
    bankSyariah.setBunga(0);

    bankUmum.info();
    bankPribadi.info();
    bankPasar.info();
    bankSyariah.info();
  }
}
