package com.ahmad.module5.tugas;

public class Car {
  String constuctorName;

  public Car() {
    System.out.println("CARR Default constuctor");
  }

  public Car(String constuctorName) {
    this.constuctorName = constuctorName;
  }

  public void info() {
    System.out.println(this.constuctorName);
  }
}
