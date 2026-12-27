package com.ahmad.ui;

import javax.swing.*;
import java.awt.*;
import java.util.function.BiConsumer;

public class TodoFormPanel extends JPanel {
  private final JTextField titleField = new JTextField();
  private final JTextField descField = new JTextField();

  public TodoFormPanel(BiConsumer<String, String> onSubmit) {
    setLayout(new GridLayout(3, 2, 6, 6));
    setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

    add(new JLabel("Judul:"));
    add(titleField);
    add(new JLabel("Deskripsi:"));
    add(descField);

    JButton addButton = new JButton("Tambah");
    addButton.addActionListener(e -> {
      onSubmit.accept(titleField.getText(), descField.getText());
    });

    add(new JLabel());
    add(addButton);
  }

  public void clearFields() {
    titleField.setText("");
    descField.setText("");
    titleField.requestFocusInWindow();
  }
}
