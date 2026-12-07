package tugasabstrakinterface;

public class MainInterface {
  public static void main(String[] args) {
    Payable budi = new PermanentEmployee("Budi", "EMP001", 3_500_000, 500_000);
    Payable citra = new ContractEmployee("Citra", "EMP002", 3_000_000, 10);
    Payable andi = new Freelancer("Andi", 150_000, 20);

    System.out.printf("Gaji %s : %.2f%n", budi.getName(), budi.calculatePay());
    System.out.printf("Gaji %s : %.2f%n", citra.getName(), citra.calculatePay());
    System.out.printf("Gaji %s : %.2f%n", andi.getName(), andi.calculatePay());

    double total = budi.calculatePay() + citra.calculatePay() + andi.calculatePay();
    System.out.printf("%nTotal gaji dibayar : %.2f%n", total);
  }
}
