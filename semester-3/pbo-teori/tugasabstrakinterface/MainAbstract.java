package tugasabstrakinterface;

public class MainAbstract {
  public static void main(String[] args) {
    Employee e1 = new PermanentEmployee("Budi", "EMP001", 3500000, 500000);
    Employee e2 = new PermanentEmployee("Sinta", "EMP002", 4000000, 400000);
    System.out.println("=== Employee 1 ===");
    e1.displayInfo();
    System.out.println("\n=== Employee 2 ===");
    e2.displayInfo();
  }
}
