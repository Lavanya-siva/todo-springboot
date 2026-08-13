package com.example.helloWorld.controller;

import com.example.helloWorld.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import com.example.helloWorld.model.*;
import org.springframework.data.domain.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users/todo")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @GetMapping
    public ResponseEntity<List<Task>> getTodoList() {
        return new ResponseEntity<>(todoService.get(), HttpStatus.OK);
    }

    @GetMapping("pages")
    public ResponseEntity<Page<Task>> getTodoListByPage(@RequestParam(defaultValue = "10") int page, @RequestParam(defaultValue = "10") int size) {
        return new ResponseEntity<>(todoService.getByPage(page,size), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getByIdTodo(@PathVariable Long id) {
        try{
            Task task = todoService.getById(id);
            return new ResponseEntity<>(task, HttpStatus.OK);
        } catch(Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<Task> addToDo( @Valid @RequestBody Task task) {
        return new ResponseEntity<>(todoService.add(task), HttpStatus.CREATED);
    }
    @PutMapping("/update")
    public ResponseEntity<Task> updateToDo(@RequestBody Task task) {
        return new ResponseEntity<>(todoService.update(task), HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Task> updateByIdToDo(@PathVariable Long id, @RequestBody Task task) {
        try{
            Task updateTask = todoService.updateById(id,task);
            return new ResponseEntity<>(updateTask, HttpStatus.OK);
        } catch(Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<Task> partialUpdateByIdToDo(@PathVariable Long id, @RequestBody Task task) {
        try{
            Task updateTask = todoService.partialUpdateById(id,task);
            return new ResponseEntity<>(updateTask, HttpStatus.OK);
        } catch(Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteToDo(@PathVariable Long id) {
        try{
            todoService.remove(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch(Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}