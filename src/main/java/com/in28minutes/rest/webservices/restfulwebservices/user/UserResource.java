package com.in28minutes.rest.webservices.restfulwebservices.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserResource {
  private final UserDaoService userDaoService;

  public UserResource(UserDaoService userDaoService) {
    this.userDaoService = userDaoService;
  }

  @GetMapping(path = "/users/{id}")
  public User getUserById(@PathVariable int id) {
    return userDaoService.getUserById(id);
  }

  @GetMapping(path = "/users")
  public List<User> retrieveAllUsers() {
    return userDaoService.findAll();
  }
}
