package com.in28minutes.rest.webservices.restfulwebservices.versioning.v1.user;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class UserDaoService {
  private static final List<User> users = new ArrayList<>();
  public static int usersCount = 0;

  static {
    users.add(new User(++usersCount, "Adam", LocalDate.now().minusYears(30)));
    users.add(new User(++usersCount, "Eve", LocalDate.now().minusYears(25)));
    users.add(new User(++usersCount, "Jim", LocalDate.now().minusYears(20)));
  }

  // findOne(int id)
  public User getUserById(int id) {
    return users.stream().filter((user) -> user.getId().equals(id))
      .findFirst().orElse(null);
  }

  public void deleteUserById(int id) {
    users.removeIf((user) -> user.getId().equals(id));
  }

  public List<User> findAll() {
    return users;
  }

  public User save(User user) {
    user.setId(++usersCount);
    users.add(user);
    return user;
  }
}
