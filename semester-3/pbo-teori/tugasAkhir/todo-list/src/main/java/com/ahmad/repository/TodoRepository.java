package com.ahmad.repository;

import com.ahmad.database.DatabaseOperations;
import com.ahmad.model.Todo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TodoRepository extends Repository<Todo> {
  private static final String INSERT_TODO = "INSERT INTO todos (title, description, isCompleted) VALUES (?,?,?) RETURNING *";
  private static final String UPDATE_TODO = "UPDATE todos SET title=?, description=?, isCompleted=? WHERE id=? RETURNING *";
  private static final String DELETE_TODO_BY_ID = "DELETE FROM todos WHERE id=? RETURNING *";
  private static final String SELECT_ALL_TODO = "SELECT * FROM todos";
  private static final String SELECT_TODO_BY_ID = "SELECT * FROM todos WHERE id=?";

  private Todo mapRow(ResultSet resultSet) throws SQLException {
    return new Todo(
        resultSet.getInt("id"),
        resultSet.getString("title"),
        resultSet.getString("description"),
        resultSet.getBoolean("isCompleted"));
  }

  public TodoRepository(DatabaseOperations db) {
    super(db);
  }

  @Override
  public Todo insert(Todo todo) {
    boolean completed = todo.getIsCompleted() != null && todo.getIsCompleted();

    try (ResultSet resultSet = db.query(INSERT_TODO, todo.getTitle(), todo.getDescription(), completed)) {
      return mapRow(resultSet);

    } catch (SQLException exception) {
      throw new RuntimeException(exception);
    }
  }

  @Override
  public Todo update(Todo todo) {
    boolean completed = todo.getIsCompleted() != null && todo.getIsCompleted();

    try (ResultSet resultSet = db.query(UPDATE_TODO, todo.getTitle(), todo.getDescription(), completed,
        todo.getId())) {
      return mapRow(resultSet);

    } catch (SQLException exception) {
      throw new RuntimeException(exception);
    }
  }

  @Override
  public Todo delete(int id) {
    try (ResultSet resultSet = db.query(DELETE_TODO_BY_ID, id)) {
      return mapRow(resultSet);

    } catch (SQLException exception) {
      throw new RuntimeException(exception);
    }
  }

  @Override
  public Todo[] findAll() {
    try (ResultSet resultSet = db.query(SELECT_ALL_TODO)) {

      ArrayList<Todo> todoList = new ArrayList<>();
      while (resultSet.next()) {
        todoList.add(mapRow(resultSet));
      }

      return todoList.toArray(new Todo[0]);

    } catch (SQLException exception) {
      throw new RuntimeException(exception);
    }
  }

  @Override
  public Todo findById(int id) {
    try (ResultSet resultSet = db.query(SELECT_TODO_BY_ID, id)) {
      return mapRow(resultSet);

    } catch (SQLException exception) {
      throw new RuntimeException(exception);
    }
  }
}
