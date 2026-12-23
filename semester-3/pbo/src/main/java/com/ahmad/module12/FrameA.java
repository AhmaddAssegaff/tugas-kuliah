package com.ahmad.module12;

import java.awt.Container;

import javax.swing.JButton;
import javax.swing.JFrame;

public class FrameA extends JFrame {
  FrameA() {
    super("Frame dan Button");

    setSize(100, 50);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setVisible(true);
    setLocationRelativeTo(null);
  }

  public static void main(String[] args) {
    FrameA frameA = new FrameA();
    Container container = frameA.getContentPane();

    JButton jButton = new JButton("OK");
    container.add(jButton);

    frameA.setVisible(true);
  }
}
