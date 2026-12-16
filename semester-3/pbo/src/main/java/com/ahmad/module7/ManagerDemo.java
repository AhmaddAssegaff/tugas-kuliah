package com.ahmad.module7;

public class ManagerDemo {
  public static void main(String[] args) {
    Manager manager1 = new Manager();
    manager1.setNama("Manager 1 Ahmad");
    manager1.setUsia(25);
    manager1.setJamKerja(8.5f);
    manager1.setGajiPokok(5000000);

    Manager manager2 = new Manager();
    manager2.setNama("Manager 2 Ahmad");
    manager2.setUsia(28);
    manager2.setJamKerja(9.0f);
    manager2.setGajiPokok(6000000);

    Manager manager3 = new Manager();
    manager3.setNama("Manager 3 Ahmad");
    manager3.setUsia(22);
    manager3.setJamKerja(8.0f);

    Manager manager4 = new Manager();
    manager4.setNama("Manager 4 Ahmad");
    manager4.setUsia(23);
    manager4.setJamKerja(8.5f);

    Manager manager5 = new Manager();
    manager5.setNama("Manager 5 Ahmad");
    manager5.setUsia(24);
    manager5.setJamKerja(7.5f);

    tampilkanInfoWithGaji(1, manager1);
    tampilkanInfoWithGaji(2, manager2);

    tampilkanInfo(3, manager3);
    tampilkanInfo(4, manager4);
    tampilkanInfo(5, manager5);
  }

  private static void tampilkanInfo(int nomor, Manager m) {
    System.out.println("Manager #" + nomor);
    System.out.println("  Nama      : " + m.getNama());
    System.out.println("  Usia      : " + m.getUsia() + " tahun");
    System.out.println("  Jam Kerja : " + m.getJamKerja() + " jam");
    System.out.println("-----------------------------------------");
  }

  private static void tampilkanInfoWithGaji(int nomor, Manager m) {
    System.out.println("Manager #" + nomor);
    System.out.println("  Nama          : " + m.getNama());
    System.out.println("  Usia          : " + m.getUsia() + " tahun");
    System.out.println("  Jam Kerja     : " + m.getJamKerja() + " jam");
    System.out.printf("  Gaji Pokok    : Rp %,.0f%n", m.getGajiPokok());
    System.out.printf("  Total Gaji    : Rp %,.0f%n", m.getTotalGaji());
    System.out.println("-----------------------------------------");
  }
}
