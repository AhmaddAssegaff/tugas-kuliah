package com.ahmad.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager implements DatabaseOperations {
  private static final String DATABASE_URL = "jdbc:sqlite:todos.db";

  public DatabaseManager() {
    initDatabase();
  }

  @Override
  public Connection getConnection() throws SQLException {
    return DriverManager.getConnection(DATABASE_URL);
  }

  private void initDatabase() {
    String createTableSql = "CREATE TABLE IF NOT EXISTS todos (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, description TEXT, isCompleted BOOLEAN NOT NULL DEFAULT 0);";
    try (Connection connection = getConnection();
        Statement statement = connection.createStatement()) {
      statement.execute(createTableSql);
    } catch (SQLException exception) {
      throw new RuntimeException(exception);
    }
  }

  @Override
  public ResultSet query(String sql, Object... parameters) throws SQLException {
    Connection connection = getConnection();
    PreparedStatement preparedStatement = connection.prepareStatement(sql);
    for (int index = 0; index < parameters.length; index++) {
      preparedStatement.setObject(index + 1, parameters[index]);
    }
    return preparedStatement.executeQuery();
  }

  @Override
  public int execute(String sql, Object... parameters) throws SQLException {
    try (Connection connection = getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
      for (int index = 0; index < parameters.length; index++) {
        preparedStatement.setObject(index + 1, parameters[index]);
      }
      return preparedStatement.executeUpdate();
    }
  }
}
