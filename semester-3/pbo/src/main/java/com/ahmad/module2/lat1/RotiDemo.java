package com.ahmad.module2.lat1;

public class RotiDemo {
  public static void main(String[] args) {
    Roti Roti1 = new Roti();

    Roti1.setColor("white");
    Roti1.setTaste("enak");
    Roti1.setWight(150);
    Roti1.setPrice(100000);

    Roti1.printBread();

    Roti roti2 = new Roti();

    roti2.setColor("black");
    roti2.setTaste("enak 2");
    roti2.setWight(10);
    roti2.setPrice(1000);

    roti2.printBread();

    Roti roti3 = new Roti();

    roti3.setColor("red");
    roti3.setTaste("enak 3");
    roti3.setWight(1);
    roti3.setPrice(100000);

    roti3.printBread();

    Roti roti4 = new Roti();

    roti4.setColor("red");
    roti4.setTaste("enak 3");
    roti4.setWight(1);
    roti4.setPrice(100000);

    roti4.printBread();
  }
}
