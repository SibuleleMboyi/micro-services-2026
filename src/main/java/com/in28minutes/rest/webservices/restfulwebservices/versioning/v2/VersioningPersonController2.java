package com.in28minutes.rest.webservices.restfulwebservices.versioning.v2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v2")
public class VersioningPersonController2 {
  @GetMapping("/person")
  public PersonV2 getFirstVersionOfPerson() {
    return new PersonV2(new Name("Bob", "Charlie"));
  }
}
