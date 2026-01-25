package com.example.quickTask;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200") // Enable CORS for Angular
public class TaskController {

    @Autowired
    private TaskRepository repository;

    // GET ALL (With optional Sorting)
    @GetMapping
    public List<Task> getAllTasks(@RequestParam(required = false) String sortBy) {
        if (sortBy != null) {
            return repository.findAll(Sort.by(Sort.Direction.ASC, sortBy));
        }
        return repository.findAll();
    }

    // FILTER by Priority
    @GetMapping("/filter")
    public List<Task> filterByPriority(@RequestParam String priority) {
        return repository.findByPriority(priority);
    }

    // CREATE
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return repository.save(task);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        repository.deleteById(id);
    }
}