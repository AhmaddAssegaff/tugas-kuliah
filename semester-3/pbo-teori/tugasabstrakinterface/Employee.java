package tugasabstrakinterface;

interface Payable {
 double calculatePay();

 String getName();
}

interface Taxable {
 double TAX_RATE = 0.05;

 double calculateTax();
}

abstract class Employee implements Payable {
 private String name;
 private String id;
 private double baseSalary;

 public Employee(String name, String id, double baseSalary) {
  this.name = name;
  this.id = id;
  this.baseSalary = baseSalary;
 }

 public String getName() {
  return name;
 }

 public String getId() {
  return id;
 }

 public double getBaseSalary() {
  return baseSalary;
 }

 public void displayInfo() {
  System.out.println("ID : " + id);
  System.out.println("Name : " + name);
  System.out.printf("Base : %.2f%n", baseSalary);
 }

 public abstract double calculatePay();
}
