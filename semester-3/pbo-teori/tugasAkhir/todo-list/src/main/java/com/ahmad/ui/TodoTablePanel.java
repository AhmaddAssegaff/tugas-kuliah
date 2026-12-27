package com.ahmad.ui;

import com.ahmad.model.Todo;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class TodoTablePanel extends JPanel {
  private final DefaultTableModel tableModel;
  private final JTable todoTable;
  private final List<Todo> currentTodos = new ArrayList<>();
  private boolean updatingTable = false;

  public TodoTablePanel(BiConsumer<Todo, Boolean> onCompletedChanged) {
    setLayout(new BorderLayout());

    String[] columns = { "ID", "Judul", "Deskripsi", "Selesai" };
    tableModel = new DefaultTableModel(columns, 0) {
      @Override
      public Class<?> getColumnClass(int columnIndex) {
        return columnIndex == 3 ? Boolean.class : Object.class;
      }

      @Override
      public boolean isCellEditable(int row, int column) {
        return column == 3;
      }
    };

    tableModel.addTableModelListener((TableModelEvent e) -> {
      if (updatingTable)
        return;
      if (e.getType() == TableModelEvent.UPDATE && e.getColumn() == 3) {
        int row = e.getFirstRow();
        if (row >= 0 && row < currentTodos.size()) {
          Todo todo = currentTodos.get(row);
          Boolean newValue = (Boolean) tableModel.getValueAt(row, 3);
          onCompletedChanged.accept(todo, Boolean.TRUE.equals(newValue));
        }
      }
    });

    todoTable = new JTable(tableModel);
    todoTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    todoTable.getColumnModel().getColumn(0).setMaxWidth(60);
    todoTable.getColumnModel().getColumn(3).setMaxWidth(80);
    add(new JScrollPane(todoTable), BorderLayout.CENTER);
  }

  public void setTodos(List<Todo> todos) {
    updatingTable = true;
    try {
      currentTodos.clear();
      currentTodos.addAll(todos);

      tableModel.setRowCount(0);
      for (Todo todo : todos) {
        tableModel.addRow(new Object[] {
            todo.getId(),
            todo.getTitle(),
            todo.getDescription(),
            Boolean.TRUE.equals(todo.getIsCompleted())
        });
      }
    } finally {
      updatingTable = false;
    }
  }

  public Todo getSelectedTodo() {
    int selectedRow = todoTable.getSelectedRow();
    if (selectedRow == -1 || selectedRow >= currentTodos.size()) {
      return null;
    }
    return currentTodos.get(selectedRow);
  }
}
