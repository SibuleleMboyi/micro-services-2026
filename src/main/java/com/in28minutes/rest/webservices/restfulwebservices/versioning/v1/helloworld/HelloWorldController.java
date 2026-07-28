package com.in28minutes.rest.webservices.restfulwebservices.versioning.v1.helloworld;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
@RequestMapping("/v1")
public class HelloWorldController {

  private MessageSource messageSource;

  HelloWorldController(MessageSource messageSource) {
    this.messageSource = messageSource;
  }

  @GetMapping(path = "/hello-world")
  public HelloWorldBean helloWorld() {
    return new HelloWorldBean("Hello World");
  }

  @GetMapping(path = "/hello-world/path-variable/{name}")
  public HelloWorldBean helloPathVariable(@PathVariable String name) {
    String value = String.format("Hello World: %s", name);
    return new HelloWorldBean(value);
  }

  @GetMapping(path = "/hello-world-internationalized")
  public String helloWorldInternationalized() {
    Locale locale = LocaleContextHolder.getLocale();
    return messageSource.getMessage("good.morning.message", null,
      "Default Message", locale);
  }
}
