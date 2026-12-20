package com.ahmad.module11;

public class OuterDemo {
  int num;

  private class InnerDemo {
    private void print() {
      System.out.println("Ini Merupakan Method inner class");
    }
  }

  void displayInner() {
    OuterDemo.InnerDemo inner = new OuterDemo.InnerDemo();
    inner.print();
  }
}
