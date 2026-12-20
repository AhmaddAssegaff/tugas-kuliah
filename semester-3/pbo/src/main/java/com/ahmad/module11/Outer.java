package com.ahmad.module11;

public class Outer {
  static class NestedClass {
    public void myMethod() {
      System.out.println("ini adalah method static nested class");
    }
  }

  public static void main(String[] args) {
    Outer.NestedClass nested = new Outer.NestedClass();

    nested.myMethod();
  }
}
