package com.ahmad.module10;

interface Relation {
  boolean isGreater(Object a, Object b);

  boolean isLess(Object a, Object b);

  boolean isEqual(Object a, Object b);
}

class Line implements Relation {
  private double x1;
  private double x2;
  private double y1;
  private double y2;

  public Line() {
  }

  public Line(double x1, double x2, double y1, double y2) {
    this.x1 = x1;
    this.x2 = x2;
    this.y1 = y1;
    this.y2 = y2;
  }

  public double getLength() {
    double length = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    return length;
  }

  @Override
  public boolean isGreater(Object a, Object b) {
    double aLen = ((Line) a).getLength();
    double bLen = ((Line) b).getLength();
    return (aLen > bLen);
  }

  @Override
  public boolean isLess(Object a, Object b) {
    double aLen = ((Line) a).getLength();
    double bLen = ((Line) b).getLength();
    return (aLen < bLen);
  }

  @Override
  public boolean isEqual(Object a, Object b) {
    double aLen = ((Line) a).getLength();
    double bLen = ((Line) b).getLength();
    return (aLen == bLen);
  }
}

class Main {
  public static void main(String[] args) {
    Line line1 = new Line(1, 5, 1, 4); // panjang = sqrt((5-1)^2 + (4-1)^2) = 5.0
    Line line2 = new Line(2, 5, 2, 6); // panjang = sqrt((5-2)^2 + (6-2)^2) = 5.0
    Line line3 = new Line(0, 6, 0, 8); // panjang = sqrt((6-0)^2 + (8-0)^2) = 10.0

    System.out.println("Panjang line1 : " + line1.getLength());
    System.out.println("Panjang line2 : " + line2.getLength());
    System.out.println("Panjang line3 : " + line3.getLength());

    System.out.println("line1 == line2 : " + line1.isEqual(line1, line2));
    System.out.println("line3 > line1  : " + line3.isGreater(line3, line1));
    System.out.println("line1 < line3  : " + line1.isLess(line1, line3));
  }
}
