package com.example.demo.web.view;

import com.example.demo.domain.User;
import com.example.demo.repo.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserWebController {
  private final UserRepository users;

  public UserWebController(UserRepository users) { this.users = users; }

  @GetMapping
  public String list(Model model) {
    model.addAttribute("users", users.findAll());
    return "users/list";
  }

  @GetMapping("/{id}")
  public String detail(@PathVariable Long id, Model model) {
    var user = users.findById(id).orElseThrow();
    model.addAttribute("user", user);
    model.addAttribute("tasks", user.getTasks());
    return "users/detail";
  }

  // --- Create ---
  @GetMapping("/new")
  public String createForm(Model model) {
    model.addAttribute("user", new User());
    model.addAttribute("mode", "create");
    return "users/form";
  }

  @PostMapping
  public String create(@Valid @ModelAttribute("user") User user, BindingResult br) {
    if (br.hasErrors()) return "users/form";
    users.save(user);
    return "redirect:/users";
  }

  // --- Update ---
  @GetMapping("/{id}/edit")
  public String editForm(@PathVariable Long id, Model model) {
    model.addAttribute("user", users.findById(id).orElseThrow());
    model.addAttribute("mode", "edit");
    return "users/form";
  }

@PostMapping("/{id}")
public String update(@PathVariable Long id,
                     @Valid @ModelAttribute("user") User form,
                     BindingResult br) {
  if (br.hasErrors()) return "users/form";

  var existing = users.findById(id).orElseThrow();
  existing.setUsername(form.getUsername());
  existing.setEmail(form.getEmail());

  users.save(existing);
  return "redirect:/users/" + id;
}


  // --- Delete ---
  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id) {
    users.deleteById(id);
    return "redirect:/users";
  }
}
