package com.ahmad.ui;

import com.ahmad.model.Todo;

import javax.swing.*;
import java.awt.*;

public class TodoEditDialog extends JDialog {
  private final JTextField titleField;
  private final JTextField descField;
  private final JCheckBox completedCheckBox;
  private boolean saved = false;

  public TodoEditDialog(Frame owner, Todo todo) {
    super(owner, "Edit Todo #" + todo.getId(), true);
    setSize(420, 210);
    setLocationRelativeTo(owner);
    setLayout(new BorderLayout(10, 10));

    JPanel formPanel = new JPanel(new GridLayout(3, 2, 6, 6));
    formPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));

    titleField = new JTextField(todo.getTitle());
    descField = new JTextField(todo.getDescription() == null ? "" : todo.getDescription());
    completedCheckBox = new JCheckBox("Selesai", Boolean.TRUE.equals(todo.getIsCompleted()));

    formPanel.add(new JLabel("Judul:"));
    formPanel.add(titleField);
    formPanel.add(new JLabel("Deskripsi:"));
    formPanel.add(descField);
    formPanel.add(new JLabel("Status:"));
    formPanel.add(completedCheckBox);

    add(formPanel, BorderLayout.CENTER);

    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton cancelButton = new JButton("Batal");
    JButton saveButton = new JButton("Simpan");

    cancelButton.addActionListener(e -> dispose());
    saveButton.addActionListener(e -> {
      saved = true;
      dispose();
    });

    buttonPanel.add(cancelButton);
    buttonPanel.add(saveButton);
    add(buttonPanel, BorderLayout.SOUTH);
  }

  public boolean isSaved() {
    return saved;
  }

  public String getTitleInput() {
    return titleField.getText();
  }

  public String getDescriptionInput() {
    return descField.getText();
  }

  public boolean isCompletedInput() {
    return completedCheckBox.isSelected();
  }
}
