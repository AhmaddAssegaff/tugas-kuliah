package tugaspolymorphism;

public class Ebook extends Koleksi {
  public Ebook(String judul, int tahunTerbit) {
    super(judul, tahunTerbit);
  }

  @Override
  public int hitungDenda(int terlambat) {
    return 0;
  }

  @Override
  public void info() {
    System.out.println("Jenis: Ebook");
    System.out.println("Judul Ebook: " + this.judul);
    System.out.println("Tahun Terbit Ebook: " + this.tahunTerbit);
  }
}
