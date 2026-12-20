package com.ahmad.module8.tugas4;

public class Bank {
  private int bunga;

  public int getBunga() {
    return bunga;
  }

  public void setBunga(int bunga) {
    this.bunga = bunga;
  }

  public void info() {
    System.out.println("Informasi Bank");
    System.out.println("Bunga: " + bunga + "%");
  }
}
