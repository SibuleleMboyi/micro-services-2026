package com.in28minutes.rest.webservices.restfulwebservices.user;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/users")
public class UserResource {
  private final UserDaoService userDaoService;

  public UserResource(UserDaoService userDaoService) {
    this.userDaoService = userDaoService;
  }

  @GetMapping(path = "/{id}")
  public User getUserById(@PathVariable int id) {
    return userDaoService.getUserById(id);
  }

  @GetMapping()
  public List<User> retrieveAllUsers() {
    return userDaoService.findAll();
  }

  @PostMapping()
  public void createUser(@RequestBody User user) {
    userDaoService.save(user);
  }
}
