package com.in28minutes.rest.webservices.restfulwebservices.versioning.v1.user;


import com.in28minutes.rest.webservices.restfulwebservices.jpa.UserRepository;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController()
@RequestMapping("/v1/jpa/users")
public class UserJpaResource {
    private final UserRepository userRepository;

    public UserJpaResource(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping(path = "/{id}")
    public EntityModel<User> getUserById(@PathVariable int id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            throw new UserNotFoundException("id: " + id);
        }

        EntityModel<User> entityModel = EntityModel.of(optionalUser.get());
        entityModel.add(linkTo(methodOn(this.getClass()).retrieveAllUsers()).withRel("all-users"));
        entityModel.add(linkTo(methodOn(this.getClass()).getUserById(id)).withSelfRel());
        entityModel.add(linkTo(methodOn(this.getClass()).createUser(optionalUser.get())).withRel("create-user"));
        entityModel.add(linkTo(methodOn(this.getClass()).getUserById(id)).withRel("delete-user"));
        return entityModel;
    }

    @GetMapping()
    public List<User> retrieveAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping()
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        User savedUser = userRepository.save(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @DeleteMapping(path = "/{id}")
    public void deleteUserById(@PathVariable int id) {
        userRepository.deleteById(id);
    }

    @GetMapping("/{id}/posts")
    public List<Post> retrieveAllUserPosts(@PathVariable int id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            throw new UserNotFoundException("id: " + id);
        }

        return optionalUser.get().getPosts();
    }

//    @PostMapping()
//    public ResponseEntity<User> createUserPost(@Valid @RequestBody Post post) {
//        User savedUser = userRepository.save(post);
//        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
//        return ResponseEntity.created(location).build();
//    }
//
//    @DeleteMapping(path = "/{id}")
//    public void deleteUserById(@PathVariable int id) {
//        userRepository.deleteById(id);
//    }
}
