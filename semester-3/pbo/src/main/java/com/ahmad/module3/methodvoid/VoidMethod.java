package com.ahmad.module3.methodvoid;

public class VoidMethod {
  int hour, minute, second;

  public void dur(int hour, int minute, int second) {
    this.hour = hour;
    this.minute = minute;
    this.second = second;
  }

  public void info() {
    System.out.println("Total Waktu" + hour + "jam " + minute + "menit" + second + "detik");
  }

  public static void main(String[] args) {
    VoidMethod vm = new VoidMethod();

    vm.dur(1, 30, 15);
    vm.info();
  }
}
