package com.ahmad.module12;

import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class DemoRadioButton {
  public static void main(String[] args) {
    Utama u = new Utama();
    u.setSize(1000, 100);

    JRadioButton[] teams = new JRadioButton[5];
    teams[0] = new JRadioButton("Sangat Tidak setuju");
    teams[1] = new JRadioButton("tidak setuju");
    teams[2] = new JRadioButton("kurang setuju");
    teams[3] = new JRadioButton("setuju");
    teams[4] = new JRadioButton("sangat setuju");

    JPanel panel = new JPanel();
    JLabel pernyataan = new JLabel("MODULE PBO menyenangkan");
    ButtonGroup btnGrup = new ButtonGroup();
    panel.add(pernyataan);

    for (int i = 0; i < teams.length; i++) {
      btnGrup.add(teams[i]);
      panel.add(teams[i]);
    }

    u.add(panel);
    u.setVisible(true);
  }
}
