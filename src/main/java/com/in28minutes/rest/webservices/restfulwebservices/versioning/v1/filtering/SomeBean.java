package com.in28minutes.rest.webservices.restfulwebservices.versioning.v1.filtering;

import com.fasterxml.jackson.annotation.JsonView;

public class SomeBean {

  @JsonView(View.View1.class)
  private String value1;

  @JsonView(View.View2.class)
  private String value2;
  
  @JsonView({View.View1.class, View.View2.class})
  private String value3;

  public SomeBean(String value1, String value2, String value3) {
    this.value1 = value1;
    this.value2 = value2;
    this.value3 = value3;
  }


  public String getValue1() {
    return value1;
  }

  public void setValue1(String value1) {
    this.value1 = value1;
  }

  public String getValue2() {
    return value2;
  }

  public void setValue2(String value2) {
    this.value2 = value2;
  }

  public String getValue3() {
    return value3;
  }

  public void setValue3(String value3) {
    this.value3 = value3;
  }

  @Override
  public String toString() {
    return "SomeBean{" +
      "value1='" + value1 + '\'' +
      ", value2='" + value2 + '\'' +
      ", value3='" + value3 + '\'' +
      '}';
  }
}
