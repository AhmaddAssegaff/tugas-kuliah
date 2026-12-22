package com.ahmad.module12;

import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class FrameB extends JFrame {
  FrameB() {
    super("Frame dan Button");

    setSize(500, 500);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setVisible(true);
    setLocationRelativeTo(null);
  }

  public static void main(String[] args) {
    FrameB frameB = new FrameB();
    JPanel jPanel = new JPanel();
    URL img = FrameB.class.getResource("LogoUMS.png");

    JButton jBtn = new JButton("OK");
    JButton jBtnImg = new JButton(new ImageIcon(img));

    jPanel.add(jBtn);
    jPanel.add(jBtnImg);
    frameB.add(jPanel);
    frameB.setVisible(true);
  }
}
