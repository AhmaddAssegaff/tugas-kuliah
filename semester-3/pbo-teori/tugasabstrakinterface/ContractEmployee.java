package tugasabstrakinterface;

public class ContractEmployee extends Employee {
  private int overtimeHours;

  public ContractEmployee(String name, String id, double baseSalary, int overtimeHours) {
    super(name, id, baseSalary);
    this.overtimeHours = overtimeHours;
  }

  @Override
  public double calculatePay() {
    return getBaseSalary() + (this.overtimeHours * 50_000);
  }

  @Override
  public void displayInfo() {
    super.displayInfo();
    System.out.println("Overtime : " + overtimeHours + " jam");
    System.out.printf("Total Pay : %.2f%n", calculatePay());
  }
}
