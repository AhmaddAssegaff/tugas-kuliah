package com.ahmad.module5.tugas;

public class CarAccess {
  public static void main(String[] args) {
    Car car1 = new Car();
    Car car2 = new Car("test");

    car2.info();
  }
}
