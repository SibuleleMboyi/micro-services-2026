package com.in28minutes.rest.webservices.restfulwebservices.versioning.v1.user;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController()
@RequestMapping("/v1/users")
public class UserResource {
  private final UserDaoService userDaoService;

  public UserResource(UserDaoService userDaoService) {
    this.userDaoService = userDaoService;
  }

  @GetMapping(path = "/{id}")
  public User getUserById(@PathVariable int id) {
    User user = userDaoService.getUserById(id);
    if (user == null) {
      throw new UserNotFoundException("id: " + id);
    }
    return user;
  }

  @GetMapping()
  public List<User> retrieveAllUsers() {
    return userDaoService.findAll();
  }

  @PostMapping()
  public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
    User savedUser = userDaoService.save(user);
    URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
    return ResponseEntity.created(location).build();
  }

  @DeleteMapping(path = "/{id}")
  public void deleteUserById(@PathVariable int id) {
    userDaoService.deleteUserById(id);
  }
}
