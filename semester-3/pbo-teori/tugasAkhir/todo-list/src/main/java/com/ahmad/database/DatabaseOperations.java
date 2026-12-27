package com.ahmad.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public interface DatabaseOperations {
  Connection getConnection() throws SQLException;

  ResultSet query(String sql, Object... params) throws SQLException;

  int execute(String sql, Object... params) throws SQLException;
}
