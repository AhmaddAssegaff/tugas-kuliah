package com.ahmad.module3.pekerjaanrumah;

public class BankAcc {
  double saldo;
  int noRekening;
  String nama;

  double cekSaldo() {
    return this.saldo;
  }

  void menabung(double saldo) {
    this.saldo += saldo;
  }

  double menarik(double saldo) {
    if (saldo > this.saldo) {
      System.out.println("Saldo tidak cukup");
      return this.saldo;
    } else {
      this.saldo -= saldo;
      return this.saldo;
    }
  }

  void transfer(double saldo, BankAcc rekening) {
    if (saldo > this.saldo) {
      System.out.println("Saldo tidak cukup");
    } else {
      this.saldo -= saldo;
      rekening.menabung(saldo);
    }
  }

  public static void main(String[] args) {
    BankAcc rekening1 = new BankAcc();
    rekening1.noRekening = 123456;
    rekening1.nama = "Ihsan";
    rekening1.saldo = 1000000;

    BankAcc rekening2 = new BankAcc();
    rekening2.noRekening = 654321;
    rekening2.nama = "Ahmad";
    rekening2.saldo = 500000;

    System.out.println("Saldo awal rekening 1: " + rekening1.cekSaldo());
    System.out.println("Saldo awal rekening 2: " + rekening2.cekSaldo());

    rekening1.menabung(500000);
    System.out.println("Saldo setelah menabung di rekening 1: " + rekening1.cekSaldo());

    rekening1.menarik(200000);
    System.out.println("Saldo setelah menarik di rekening 1: " + rekening1.cekSaldo());

    rekening1.transfer(300000, rekening2);
    System.out.println("Saldo setelah transfer dari rekening 1 ke rekening 2:");
    System.out.println("Rekening 1: " + rekening1.cekSaldo());
    System.out.println("Rekening 2: " + rekening2.cekSaldo());
  }
}
