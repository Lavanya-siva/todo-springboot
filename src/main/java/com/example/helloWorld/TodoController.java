package com.example.helloWorld;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import com.example.helloWorld.model.Task;

@RestController
@RequestMapping("/users/todo")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @GetMapping
    public ArrayList<String> getTodoList() {
        return todoService.get();
    }

    @GetMapping("/{id}")
    public String getByIdTodo(@PathVariable int id) {
        return todoService.getById(id);
    }

    @PostMapping("/add")
    public ArrayList<String> addToDo(@RequestBody Task task) {
        return todoService.add(task.getTask());
    }

    @PutMapping("/update/{id}")
    public ArrayList<String> updateToDo(@PathVariable int id, @RequestBody Task task) {
        return todoService.update(id, task.getTask());
    }

    @DeleteMapping("/delete/{id}")
    public ArrayList<String> deleteToDo(@PathVariable int id) {
        return todoService.remove(id);
    }
}