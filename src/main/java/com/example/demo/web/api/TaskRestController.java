package com.example.demo.web.api;

import com.example.demo.domain.Task;
import com.example.demo.repo.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskRestController {
  private final TaskRepository tasks;
  public TaskRestController(TaskRepository tasks) { this.tasks = tasks; }

  @GetMapping public List<Task> all() { return tasks.findAll(); }

  @GetMapping("/{id}")
  public ResponseEntity<Task> one(@PathVariable Long id) {
    return tasks.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Task> create(@RequestBody Task body) {
    var saved = tasks.save(body);
    return ResponseEntity.created(URI.create("/api/tasks/" + saved.getId())).body(saved);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    if (!tasks.existsById(id)) return ResponseEntity.notFound().build();
    tasks.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
