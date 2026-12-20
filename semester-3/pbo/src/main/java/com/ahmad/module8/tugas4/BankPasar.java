package com.ahmad.module8.tugas4;

public class BankPasar extends BankUmum {
  @Override
  public void setBunga(int bunga) {
    super.setBunga(bunga);
  }

  @Override
  public void info() {
    super.info();
    System.out.println(getBunga());
  }
}
