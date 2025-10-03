package com.example.demo.web.view;

import com.example.demo.domain.Task;
import com.example.demo.domain.TaskStatus;
import com.example.demo.repo.TaskRepository;
import com.example.demo.repo.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskWebController {
  private final TaskRepository tasks;
  private final UserRepository users;

  public TaskWebController(TaskRepository tasks, UserRepository users) {
    this.tasks = tasks; this.users = users;
  }

  @GetMapping
  public String list(Model model) {
    model.addAttribute("tasks", tasks.findAll());
    return "tasks/list";
  }

  @GetMapping("/{id}")
  public String detail(@PathVariable Long id, Model model) {
    var task = tasks.findById(id).orElseThrow();
    model.addAttribute("task", task);
    return "tasks/detail";
  }

  // --- Create ---
  @GetMapping("/new")
  public String createForm(Model model) {
    model.addAttribute("task", new Task());
    model.addAttribute("statuses", TaskStatus.values());
    model.addAttribute("users", users.findAll());
    model.addAttribute("mode", "create");
    return "tasks/form";
  }

  @PostMapping
  public String create(@Valid @ModelAttribute("task") Task task, BindingResult br, Model model) {
    if (br.hasErrors()) {
      model.addAttribute("statuses", TaskStatus.values());
      model.addAttribute("users", users.findAll());
      return "tasks/form";
    }
    tasks.save(task);
    return "redirect:/tasks";
  }

  // --- Update ---
  @GetMapping("/{id}/edit")
  public String editForm(@PathVariable Long id, Model model) {
    model.addAttribute("task", tasks.findById(id).orElseThrow());
    model.addAttribute("statuses", TaskStatus.values());
    model.addAttribute("users", users.findAll());
    model.addAttribute("mode", "edit");
    return "tasks/form";
  }

@PostMapping("/{id}")
public String update(@PathVariable Long id,
                     @Valid @ModelAttribute("task") Task form,
                     BindingResult br,
                     Model model) {
  if (br.hasErrors()) {
    model.addAttribute("statuses", TaskStatus.values());
    model.addAttribute("users", users.findAll());
    return "tasks/form";
  }

  var existing = tasks.findById(id).orElseThrow();
  existing.setTitle(form.getTitle());
  existing.setDescription(form.getDescription());
  existing.setStatus(form.getStatus());
  existing.setDueDate(form.getDueDate());
  existing.setAssignee(form.getAssignee());

  tasks.save(existing);
  return "redirect:/tasks/" + id;
}

  // --- Delete ---
  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id) {
    tasks.deleteById(id);
    return "redirect:/tasks";
  }
}
