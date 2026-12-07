package tugasabstrakinterface;

class Freelancer implements Payable, Taxable {
  private String name;
  private double ratePerHour;
  private int hours;

  public Freelancer(String name, double ratePerHour, int hours) {
    this.name = name;
    this.ratePerHour = ratePerHour;
    this.hours = hours;
  }

  public String getName() {
    return name;
  }

  @Override
  public double calculatePay() {
    return ratePerHour * hours;
  }

  @Override
  public double calculateTax() {
    return calculatePay() * TAX_RATE;
  }
}
