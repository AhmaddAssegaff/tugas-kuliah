package tugaspolymorphism;

public abstract class Koleksi {
  protected String judul;
  protected int tahunTerbit;

  public Koleksi(String judul, int tahunTerbit) {
    this.judul = judul;
    this.tahunTerbit = tahunTerbit;
  }

  public abstract int hitungDenda(int terlambat);

  public abstract void info();
}
