package com.ahmad.module;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class FormMahasiswa extends JFrame {

  private final MahasiswaCRUD crud = new MahasiswaCRUD();
  private final DefaultTableModel tableModel;
  private final JTable table;
  private final JTextField fieldNim = new JTextField(15);
  private final JTextField fieldNama = new JTextField(20);
  private final JTextField fieldJurusan = new JTextField(20);
  private String selectedNim;

  public FormMahasiswa() {
    super("Data Mahasiswa");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setSize(720, 450);
    setLocationRelativeTo(null);

    tableModel = new DefaultTableModel(new Object[]{"NIM", "Nama", "Jurusan"}, 0);
    table = new JTable(tableModel);
    table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    table.getSelectionModel().addListSelectionListener(e -> {
      if (!e.getValueIsAdjusting()) {
        loadSelected();
      }
    });

    JButton btnInsert = new JButton("Insert");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");
    JButton btnClear = new JButton("Clear");

    btnInsert.addActionListener(e -> insert());
    btnUpdate.addActionListener(e -> update());
    btnDelete.addActionListener(e -> delete());
    btnClear.addActionListener(e -> clearFields());

    JPanel form = new JPanel(new GridBagLayout());
    form.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(4, 4, 4, 4);
    gbc.anchor = GridBagConstraints.WEST;

    addFormRow(form, gbc, 0, "NIM:", fieldNim);
    addFormRow(form, gbc, 1, "Nama:", fieldNama);
    addFormRow(form, gbc, 2, "Jurusan:", fieldJurusan);

    JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
    buttons.add(btnInsert);
    buttons.add(btnUpdate);
    buttons.add(btnDelete);
    buttons.add(btnClear);

    JPanel top = new JPanel(new BorderLayout());
    top.add(form, BorderLayout.CENTER);
    top.add(buttons, BorderLayout.SOUTH);

    add(top, BorderLayout.NORTH);
    add(new JScrollPane(table), BorderLayout.CENTER);

    loadData();
    setVisible(true);
  }

  private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String label, JTextField field) {
    gbc.gridx = 0;
    gbc.gridy = row;
    gbc.fill = GridBagConstraints.NONE;
    gbc.weightx = 0;
    panel.add(new JLabel(label), gbc);

    gbc.gridx = 1;
    gbc.gridy = row;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1.0;
    panel.add(field, gbc);

    gbc.fill = GridBagConstraints.NONE;
    gbc.weightx = 0;
  }

  private void loadData() {
    tableModel.setRowCount(0);
    try {
      for (Mahasiswa mahasiswa : crud.getAll()) {
        tableModel.addRow(new Object[]{
            mahasiswa.getNim(),
            mahasiswa.getNama(),
            mahasiswa.getJurusan()});
      }
    } catch (SQLException e) {
      showError(e);
    }
    selectedNim = null;
    table.clearSelection();
  }

  private void loadSelected() {
    int row = table.getSelectedRow();
    if (row == -1) {
      return;
    }
    selectedNim = (String) tableModel.getValueAt(row, 0);
    fieldNim.setText(selectedNim);
    fieldNama.setText((String) tableModel.getValueAt(row, 1));
    fieldJurusan.setText((String) tableModel.getValueAt(row, 2));
  }

  private void clearFields() {
    fieldNim.setText("");
    fieldNama.setText("");
    fieldJurusan.setText("");
    selectedNim = null;
    table.clearSelection();
    fieldNim.requestFocusInWindow();
  }

  private void insert() {
    if (!isFilled()) {
      return;
    }

    try {
      crud.insert(new Mahasiswa(
          fieldNim.getText().trim(),
          fieldNama.getText().trim(),
          fieldJurusan.getText().trim()));
      JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");
      clearFields();
      loadData();
    } catch (SQLException e) {
      showError(e);
    }
  }

  private void update() {
    if (selectedNim == null) {
      JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu.", "Pilih Data", JOptionPane.WARNING_MESSAGE);
      return;
    }
    if (!selectedNim.equals(fieldNim.getText().trim())) {
      JOptionPane.showMessageDialog(this, "NIM tidak boleh diubah saat update.", "Validasi", JOptionPane.WARNING_MESSAGE);
      return;
    }
    if (!isFilled()) {
      return;
    }

    try {
      crud.update(new Mahasiswa(
          fieldNim.getText().trim(),
          fieldNama.getText().trim(),
          fieldJurusan.getText().trim()));
      JOptionPane.showMessageDialog(this, "Data berhasil diperbarui.");
      loadData();
    } catch (SQLException e) {
      showError(e);
    }
  }

  private void delete() {
    if (selectedNim == null) {
      JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu.", "Pilih Data", JOptionPane.WARNING_MESSAGE);
      return;
    }

    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Hapus data dengan NIM " + selectedNim + "?",
        "Konfirmasi Hapus",
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) {
      return;
    }

    try {
      crud.delete(selectedNim);
      JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
      clearFields();
      loadData();
    } catch (SQLException e) {
      showError(e);
    }
  }

  private boolean isFilled() {
    if (fieldNim.getText().trim().isEmpty()
        || fieldNama.getText().trim().isEmpty()
        || fieldJurusan.getText().trim().isEmpty()) {
      JOptionPane.showMessageDialog(this, "Semua field harus diisi.", "Validasi", JOptionPane.WARNING_MESSAGE);
      fieldNim.requestFocusInWindow();
      return false;
    }
    return true;
  }

  private void showError(SQLException e) {
    JOptionPane.showMessageDialog(this,
        "Terjadi kesalahan database: " + e.getMessage(),
        "Error",
        JOptionPane.ERROR_MESSAGE);
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(FormMahasiswa::new);
  }
}