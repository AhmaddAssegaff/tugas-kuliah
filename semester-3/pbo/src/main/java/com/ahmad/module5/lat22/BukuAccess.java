package com.ahmad.module5.lat22;

public class BukuAccess {
  public static void main(String[] args) {
    Buku buku1 = new Buku("Andrea Hirata", "Laskar Pelangi", 2005, 12, 95000);
    Buku buku2 = new Buku("Tere Liye", "Bumi", 2014, 8, 89000);
    Buku buku3 = new Buku("Dee Lestari", "Perahu Kertas", 2009, 5, 85000);
    Buku buku4 = new Buku("Pramoedya Ananta Toer", "Bumi Manusia", 1980, 10, 120000);
    Buku buku5 = new Buku("Ahmad Fuadi", "Negeri 5 Menara", 2009, 7, 98000);
    Buku buku6 = new Buku("Raditya Dika", "Kambing Jantan", 2005, 6, 75000);
    Buku buku7 = new Buku("Eka Kurniawan", "Lelaki Harimau", 2004, 4, 90000);
    Buku buku8 = new Buku("Boy Candra", "Senja, Hujan, dan Cerita yang Telah Usai", 2015, 3, 79000);
    Buku buku9 = new Buku("J. K. Rowling", "Harry Potter", 1997, 15, 150000);
    Buku buku10 = new Buku("George Orwell", "1984", 1949, 9, 110000);

    buku1.info();
    buku2.info();
    buku3.info();
    buku4.info();
    buku5.info();
    buku6.info();
    buku7.info();
    buku8.info();
    buku9.info();
    buku10.info();
  }
}
