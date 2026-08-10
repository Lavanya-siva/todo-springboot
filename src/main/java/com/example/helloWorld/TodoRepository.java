package com.example.helloWorld;

import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class TodoRepository {
    ArrayList<String> todoList = new ArrayList<>();

    public ArrayList<String> getTodo() {
        return todoList;
    }

    public String getByIdTodo(int id) {
        if (id < 0 || id >= todoList.size()) {
            return "Enter valid id";
        }
        return todoList.get(id);
    }

    public ArrayList<String> addTodo(String value) {
        todoList.add(value);
        return todoList;
    }

    public ArrayList<String> deleteTodo(int index) {
        if (index < 0 || index >= todoList.size()) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        todoList.remove(index);
        return todoList;
    }

    public ArrayList<String> updateTodo(String value, int index) {
        if (index < 0 || index >= todoList.size()) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        todoList.set(index, value);
        return todoList;
    }
}