package com.in28minutes.rest.webservices.restfulwebservices.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
  @GetMapping(path = "/hello-world")
  public HelloWorldBean helloWorld() {
    return new HelloWorldBean("Hello World");
  }

  @GetMapping(path = "/hello-world/path-variable/{name}")
  public HelloWorldBean helloPathVariable(@PathVariable String name) {
    String value = String.format("Hello World: %s", name);
    return new HelloWorldBean(value);
  }
}
