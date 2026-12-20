package com.ahmad.module8.latihan;

public class Kucing extends Pet {
  @Override
  public String perilaku() {
    return "Hewan Lucu";
  }

  @Override
  public void beriNama(String nama) {
    super.beriNama(nama);
  }

  @Override
  public String panggilNama() {
    return super.panggilNama();
  }

  @Override
  public String kesukaan() {
    return "Menyukai Ikan";
  }

  @Override
  public String bersuara() {
    return "meow.... meowwww";
  }
}
