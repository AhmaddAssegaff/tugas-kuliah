package com.ahmad.module6.MultiInheritance;

public class InheritanceTest {
  public static void main(String[] args) {
    A a = new A();
    B b = new B();
    C c = new C();

    a.MessageA();

    b.MessageB();
    b.MessageA();

    c.MessageA();
    c.MessageB();
    c.MessageC();
  }
}
