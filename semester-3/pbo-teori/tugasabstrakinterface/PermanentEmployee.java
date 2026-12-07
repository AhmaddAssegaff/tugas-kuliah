package tugasabstrakinterface;

class PermanentEmployee extends Employee implements Taxable {
  private double allowance;

  public PermanentEmployee(String name, String id, double baseSalary, double allowance) {
    super(name, id, baseSalary);
    this.allowance = allowance;
  }

  public double getAllowance() {
    return allowance;
  }

  @Override
  public double calculatePay() {
    return getBaseSalary() + allowance;
  }

  @Override
  public double calculateTax() {
    return getBaseSalary() * TAX_RATE;
  }

  @Override
  public void displayInfo() {
    super.displayInfo();
    System.out.printf("Allowance : %.2f%n", allowance);
    System.out.printf("Total Pay : %.2f%n", calculatePay());
  }

}
