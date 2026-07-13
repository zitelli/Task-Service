package com.example.taskservice.controller;

import com.example.taskservice.model.TaskDocument;
import com.example.taskservice.repository.TaskElasticsearchRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000")  // allow React dev server
@Profile("!test")
public class TaskController {

    private final TaskElasticsearchRepository repo;

    public TaskController(TaskElasticsearchRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Iterable<TaskDocument> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public TaskDocument create(@RequestBody TaskDocument task) {
        task.setId(null); // ensure new record
        task.setCreatedAt(new Date());          // data/hora atual
        // deadlineDays já vem no corpo da requisição
        return repo.save(task);
    }

    @PutMapping("/{id}")
    public TaskDocument update(@PathVariable String id, @RequestBody TaskDocument updated) {
        return repo.findById(id).map(task -> {
            task.setTitle(updated.getTitle());
            task.setDescription(updated.getDescription());
            task.setCompleted(updated.isCompleted());
            return repo.save(task);
        }).orElseThrow(() -> new RuntimeException("Task not found"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repo.deleteById(id);
    }
}