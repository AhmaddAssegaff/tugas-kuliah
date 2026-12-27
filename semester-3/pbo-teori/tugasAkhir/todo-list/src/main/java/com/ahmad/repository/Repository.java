package com.ahmad.repository;

import com.ahmad.database.DatabaseOperations;

public abstract class Repository<T> {
  protected final DatabaseOperations db;

  protected Repository(DatabaseOperations db) {
    this.db = db;
  }

  public abstract T insert(T entity);

  public abstract T update(T entity);

  public abstract T delete(int id);

  public abstract T[] findAll();

  public abstract T findById(int id);
}
