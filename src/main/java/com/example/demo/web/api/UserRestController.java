package com.example.demo.web.api;

import com.example.demo.domain.User;
import com.example.demo.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserRestController {
  private final UserRepository users;
  public UserRestController(UserRepository users) { this.users = users; }

  @GetMapping public List<User> all() { return users.findAll(); }

  @GetMapping("/{id}")
  public ResponseEntity<User> one(@PathVariable Long id) {
    return users.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<User> create(@RequestBody User body) {
    var saved = users.save(body);
    return ResponseEntity.created(URI.create("/api/users/" + saved.getId())).body(saved);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    if (!users.existsById(id)) return ResponseEntity.notFound().build();
    users.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
