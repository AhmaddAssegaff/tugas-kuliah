package com.ahmad.module8.latihan;

public class Anjing extends Pet {
  @Override
  public String perilaku() {
    return "Hewan Setia";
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
    return "Menyukai daging dan tulang";
  }

  @Override
  public String bersuara() {
    return "guk guk guk";
  }
}
