package com.ahmad.module12;

import javax.swing.JFrame;

public class Utama extends JFrame {
  public Utama() {
    super("Belajar mengenel GUI");
    setSize(300, 100);

    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setVisible(true);
    setLocationRelativeTo(null);
  }

  public static void main(String[] args) {
    Utama u = new Utama();
  }
}
