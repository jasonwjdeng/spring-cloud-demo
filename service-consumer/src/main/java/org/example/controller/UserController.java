package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@Slf4j
@RequestMapping("/users")
@RestController
public class UserController {
  @Autowired
  private RestClient restClient;

  @GetMapping("/{id}")
  public ResponseEntity<User> getUser(@PathVariable("id") Long id) {
    User user = restClient.get()
            .uri("http://localhost:8081/users/{id}", id)
            .retrieve()
            .body(User.class);
    log.info("get user by id: {}", user);
    return ResponseEntity.ok(user);
  }
}
