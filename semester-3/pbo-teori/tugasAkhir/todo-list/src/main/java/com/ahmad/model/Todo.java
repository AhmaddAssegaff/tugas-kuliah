package com.ahmad.model;

public class Todo {
  private Integer id;
  private String title;
  private String description;
  private Boolean isCompleted;

  public Todo(Integer id, String title, String description, Boolean isCompleted) {
    this.id = id;
    setTitle(title);
    setDescription(description);
    this.isCompleted = isCompleted;
  }

  public Todo(String title, String description) {
    setTitle(title);
    setDescription(description);
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("Judul todo tidak boleh kosong.");
    }
    String trimmed = title.trim();
    if (trimmed.length() > 100) {
      throw new IllegalArgumentException("Judul todo maksimal 100 karakter.");
    }
    this.title = trimmed;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    if (description == null || description.isBlank()) {
      throw new IllegalArgumentException("Deskripsi todo tidak boleh kosong.");
    }
    String trimmed = description.trim();
    if (trimmed.length() > 100) {
      throw new IllegalArgumentException("Deskripsi todo maksimal 100 karakter.");
    }
    this.description = trimmed;
  }

  public Boolean getIsCompleted() {
    return isCompleted;
  }
}
