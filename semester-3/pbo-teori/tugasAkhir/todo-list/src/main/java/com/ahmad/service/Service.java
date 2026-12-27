package com.ahmad.service;

import java.util.List;

public abstract class Service<T> {
  public abstract List<T> getAll();

  public abstract T create(T entity);

  public abstract T update(T entity);

  public abstract T delete(int id);

  public abstract T findById(int id);
}
