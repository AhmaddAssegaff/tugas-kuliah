package com.ahmad.service;

import com.ahmad.model.Todo;
import com.ahmad.repository.Repository;

import java.util.Arrays;
import java.util.List;

public class TodoService extends Service<Todo> {
    private final Repository<Todo> todoRepository;

    public TodoService(Repository<Todo> repository) {
        this.todoRepository = repository;
    }

    @Override
    public List<Todo> getAll() {
        return Arrays.asList(todoRepository.findAll());
    }

    @Override
    public Todo create(Todo todo) {
        Todo saved = todoRepository.insert(todo);
        if (saved == null)
            throw new IllegalStateException("Gagal menyimpan todo baru.");
        return saved;
    }

    @Override
    public Todo update(Todo todo) {
        Todo updated = todoRepository.update(todo);
        if (updated == null)
            throw new IllegalArgumentException("Todo dengan id " + todo.getId() + " tidak ditemukan.");
        return updated;
    }

    @Override
    public Todo delete(int id) {
        Todo deleted = todoRepository.delete(id);
        if (deleted == null)
            throw new IllegalArgumentException("Todo dengan id " + id + " tidak ditemukan.");
        return deleted;
    }

    @Override
    public Todo findById(int id) {
        return todoRepository.findById(id);
    }

    public Todo createTodo(String title, String description) {
        return create(new Todo(title, description));
    }

    public Todo updateTodo(int id, String title, String description, boolean isCompleted) {
        return update(new Todo(id, title, description, isCompleted));
    }

    public Todo toggleCompleted(int id) {
        Todo existing = findById(id);
        if (existing == null)
            throw new IllegalArgumentException("Todo dengan id " + id + " tidak ditemukan.");
        boolean next = !Boolean.TRUE.equals(existing.getIsCompleted());
        return updateTodo(id, existing.getTitle(), existing.getDescription(), next);
    }
}
