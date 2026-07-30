package com.in28minutes.rest.webservices.restfulwebservices.versioning.v1.filtering;

import com.fasterxml.jackson.annotation.JsonView;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/v1")
public class FilteringController {

  @GetMapping("/filtering")
  public SomeBean filtering() {
    return new SomeBean("value1", "value2", "value3");
  }

  @GetMapping("/filtering-list")
  public List<SomeBean> filteringList() {
    return Arrays.asList(new SomeBean("value1", "value2", "value3"), new SomeBean("value1", "value2", "value3"));
  }

  @GetMapping("/filtering-with-view")
  @JsonView(View.View1.class)
  public SomeBean filteringWithView() {
    return new SomeBean("value1", "value2", "value3");
  }

  @GetMapping("/filtering-list-with-view")
  @JsonView(View.View2.class)
  public List<SomeBean> filteringListWithView() {
    return Arrays.asList(new SomeBean("value1", "value2", "value3"), new SomeBean("value4", "value5", "value6"));
  }
}
