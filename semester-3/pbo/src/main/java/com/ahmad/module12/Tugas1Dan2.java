package com.ahmad.module12;

import java.awt.Color;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

public class Tugas1Dan2 extends JFrame {
  public Tugas1Dan2() {
    super("Demo ComboBox");
    setSize(500, 500);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
  }

  public static void main(String[] args) {
    Tugas1Dan2 d = new Tugas1Dan2();
    JPanel panel = new JPanel();

    JComboBox<String> comboBox = new JComboBox<>(
        new String[] {
            "Sangat tidak setuju",
            "Tidak setuju",
            "Kurang setuju",
            "Setuju",
            "Sangat setuju"
        });

    JLabel label = new JLabel("Modul Praktikum Pemrograman Berorientasi Objek jelas dan mudah");
    panel.add(label);

    JMenuBar menuBar = new JMenuBar();

    JMenu fileMenu = new JMenu("Ubah Warna");
    JMenuItem merah = new JMenuItem("Merah");
    JMenuItem kuning = new JMenuItem("Kuning");
    JMenuItem hijau = new JMenuItem("Hijau");

    merah.addActionListener(e -> panel.setBackground(new Color(0xff0000)));
    kuning.addActionListener(e -> panel.setBackground(new Color(0xffff00)));
    hijau.addActionListener(e -> panel.setBackground(new Color(0x00ff00)));

    fileMenu.add(merah);
    fileMenu.add(kuning);
    fileMenu.add(hijau);

    menuBar.add(fileMenu);

    d.setJMenuBar(menuBar);

    panel.add(comboBox);
    d.add(panel);
    d.setVisible(true);
  }
}
