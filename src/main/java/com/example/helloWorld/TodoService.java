package com.example.helloWorld;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    public ArrayList<String> get() {
        return todoRepository.getTodo();
    }

    public String getById(int id) {
        return todoRepository.getByIdTodo(id);
    }

    public ArrayList<String> add(String value) {
        return todoRepository.addTodo(value);
    }

    public ArrayList<String> remove(int id) {
        return todoRepository.deleteTodo(id);
    }

    public ArrayList<String> update(int index, String value) {
        return todoRepository.updateTodo(value, index);
    }
}