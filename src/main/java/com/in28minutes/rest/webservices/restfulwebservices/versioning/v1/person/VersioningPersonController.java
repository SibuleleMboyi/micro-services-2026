package com.in28minutes.rest.webservices.restfulwebservices.versioning.v1.person;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class VersioningPersonController {
  @GetMapping("/person")
  public PersonV1 getFirstVersionOfPerson() {
    return new PersonV1("Bob Charlie");
  }
}
