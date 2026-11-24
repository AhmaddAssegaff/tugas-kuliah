package tugaspolymorphism;

public class Buku extends Koleksi implements Peminjaman {
  public Buku(String judul, int tahunTerbit) {
    super(judul, tahunTerbit);
  }

  @Override
  public int hitungDenda(int terlambat) {
    return 20_000 * terlambat;
  }

  @Override
  public void info() {
    System.out.println("Jenis: Buku");
    System.out.println("Judul Buku: " + this.judul);
    System.out.println("Tahun Terbit Buku: " + this.tahunTerbit);
  }

  @Override
  public void pinjam() {
    System.out.println("Buku dipinjam");
  }

  @Override
  public void kembalikan() {
    System.out.println("Buku dikembalikan");
  }
}
