package org.denzhe;

import java.sql.*;

public class CreateDB {
    CreateDB() {
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:tasks.db");) {
            Statement stmt = connection.createStatement();
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS data(ID INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT not null UNIQUE, status TEXT not null)");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
