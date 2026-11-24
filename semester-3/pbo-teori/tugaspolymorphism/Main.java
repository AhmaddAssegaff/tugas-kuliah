package tugaspolymorphism;

public class Main {
  public static void main(String[] args) {
    Koleksi buku = new Buku("Buku Pemrograman Java", 2020);
    Koleksi ebook = new Ebook("Buku pemrograman python", 2025);

    buku.info();
    System.out.println("Denda buku : " + buku.hitungDenda(1));

    ebook.info();
    System.out.println("Denda Ebook : " + ebook.hitungDenda(1));

    Buku Buku2 = new Buku("Buku dapat di pinjam", 2002);
    Buku2.info();
    Buku2.pinjam();
    Buku2.kembalikan();
  }
}
