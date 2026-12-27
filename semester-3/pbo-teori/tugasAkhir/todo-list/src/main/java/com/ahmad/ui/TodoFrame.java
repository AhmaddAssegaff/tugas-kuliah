package com.ahmad.ui;

import com.ahmad.model.Todo;
import com.ahmad.service.TodoService;

import javax.swing.*;
import java.awt.*;

public class TodoFrame extends JFrame {
  private final TodoService todoService;
  private final TodoFormPanel formPanel;
  private final TodoTablePanel tablePanel;

  public TodoFrame(TodoService todoService) {
    this.todoService = todoService;

    setTitle("Todo App");
    setSize(650, 440);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout(10, 10));

    formPanel = new TodoFormPanel(this::handleAdd);
    tablePanel = new TodoTablePanel(this::handleCompletedChange);

    add(formPanel, BorderLayout.NORTH);
    add(tablePanel, BorderLayout.CENTER);

    JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton editButton = new JButton("Edit");
    JButton deleteButton = new JButton("Hapus");

    editButton.addActionListener(e -> handleEdit());
    deleteButton.addActionListener(e -> handleDelete());

    actionPanel.add(editButton);
    actionPanel.add(deleteButton);
    add(actionPanel, BorderLayout.SOUTH);

    loadTodos();
  }

  private void loadTodos() {
    tablePanel.setTodos(todoService.getAll());
  }

  private void handleAdd(String title, String description) {
    try {
      todoService.createTodo(title, description);
      formPanel.clearFields();
      loadTodos();
    } catch (RuntimeException ex) {
      showError(ex.getMessage());
    }
  }

  private void handleCompletedChange(Todo todo, boolean completed) {
    try {
      todoService.updateTodo(todo.getId(), todo.getTitle(), todo.getDescription(), completed);
      SwingUtilities.invokeLater(this::loadTodos);
    } catch (RuntimeException ex) {
      showError(ex.getMessage());
      SwingUtilities.invokeLater(this::loadTodos);
    }
  }

  private void handleEdit() {
    Todo selected = tablePanel.getSelectedTodo();
    if (selected == null) {
      showError("Pilih salah satu todo di tabel terlebih dahulu.");
      return;
    }

    TodoEditDialog dialog = new TodoEditDialog(this, selected);
    dialog.setVisible(true);

    if (!dialog.isSaved()) {
      return;
    }

    try {
      todoService.updateTodo(
          selected.getId(),
          dialog.getTitleInput(),
          dialog.getDescriptionInput(),
          dialog.isCompletedInput());
      loadTodos();
    } catch (RuntimeException ex) {
      showError(ex.getMessage());
    }
  }

  private void handleDelete() {
    Todo selected = tablePanel.getSelectedTodo();
    if (selected == null) {
      showError("Pilih salah satu todo di tabel terlebih dahulu.");
      return;
    }

    try {
      todoService.delete(selected.getId());
      loadTodos();
    } catch (RuntimeException ex) {
      showError(ex.getMessage());
    }
  }

  private void showError(String message) {
    JOptionPane.showMessageDialog(this, message, "Informasi", JOptionPane.WARNING_MESSAGE);
  }
}
