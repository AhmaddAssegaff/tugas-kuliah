package com.ahmad;

import com.ahmad.database.DatabaseManager;
import com.ahmad.database.DatabaseOperations;
import com.ahmad.repository.TodoRepository;
import com.ahmad.service.TodoService;
import com.ahmad.ui.TodoFrame;

public class Main {
    public static void main(String[] args) {
        DatabaseOperations db = new DatabaseManager();
        TodoRepository repository = new TodoRepository(db);
        TodoService service = new TodoService(repository);

        TodoFrame frame = new TodoFrame(service);
        frame.setVisible(true);
    }
}
