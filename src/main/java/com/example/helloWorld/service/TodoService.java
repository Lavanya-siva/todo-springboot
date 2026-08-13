package com.example.helloWorld.service;

import com.example.helloWorld.repository.TodoRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import com.example.helloWorld.model.*;


@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    public List<Task> get() {
        return todoRepository.findAll();
    }

    public Task getById(Long id) {
        return todoRepository.findById(id).orElseThrow( ()-> new RuntimeException("id not found") );
    }

    public Page<Task> getByPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return todoRepository.findAll(pageable);
    }

    public Task add(Task task) {
        return todoRepository.save(task);
    }

    public Task update(Task task) {
        return todoRepository.save(task);
    }

    public void remove(Long id) {
        Task deleteTask = getById(id);
        todoRepository.delete(deleteTask);
    }
    public Task updateById(Long id, Task task) {
        Task updateTask = getById(id);
        updateTask.setTitle(task.getTitle());
        updateTask.setDescription(task.getDescription());
        updateTask.setIsComplete(task.getIsComplete());
        return todoRepository.save(updateTask);
    }
    public Task partialUpdateById(Long id, Task task) {
        Task updateTask = getById(id);
        if (task.getTitle() != null) {
            updateTask.setTitle(task.getTitle());
        }
        if (task.getDescription() != null) {
            updateTask.setDescription(task.getDescription());
        }
        if (task.getIsComplete() != null) {
            updateTask.setIsComplete(task.getIsComplete());
        }
        return todoRepository.save(updateTask);
    }
}