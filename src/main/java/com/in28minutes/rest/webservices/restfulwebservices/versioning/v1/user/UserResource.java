package com.in28minutes.rest.webservices.restfulwebservices.versioning.v1.user;


import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController()
@RequestMapping("/v1/users")
public class UserResource {
  private final UserDaoService userDaoService;

  public UserResource(UserDaoService userDaoService) {
    this.userDaoService = userDaoService;
  }

  @GetMapping(path = "/{id}")
  public EntityModel<User> getUserById(@PathVariable int id) {
    User user = userDaoService.getUserById(id);
    if (user == null) {
      throw new UserNotFoundException("id: " + id);
    }
    EntityModel<User> entityModel = EntityModel.of(user);
    entityModel.add(linkTo(methodOn(this.getClass()).retrieveAllUsers()).withRel("all-users"));
    entityModel.add(linkTo(methodOn(this.getClass()).getUserById(id)).withSelfRel());
    entityModel.add(linkTo(methodOn(this.getClass()).createUser(user)).withRel("create-user"));
    entityModel.add(linkTo(methodOn(this.getClass()).getUserById(id)).withRel("delete-user"));
    return entityModel;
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
