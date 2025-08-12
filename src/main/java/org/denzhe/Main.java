package org.denzhe;

import net.lemnik.eodsql.QueryTool;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:tasks.db");) {
            new CreateDB();
            //create task
            Task task = new Task("cook", "in progress");
            //initialize empty task data object
            TaskDO taskDo = new TaskDO();

            //Transfer information from task to the task data object
            taskDo.setName(task.getName());
            taskDo.setStatus(task.getStatus());

            //initialize connection
            TaskDAI mng = QueryTool.getQuery(connection, TaskDAI.class);

            //save task
            mng.addTask(taskDo);
            System.out.println(mng.getTask(1));

            System.out.println("Hello, World!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}