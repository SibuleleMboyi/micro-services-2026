package com.in28minutes.rest.webservices.restfulwebservices.versioning.v1.user;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class UserNotFoundException extends RuntimeException {
  UserNotFoundException(String message) {
    super(message);
  }
}
