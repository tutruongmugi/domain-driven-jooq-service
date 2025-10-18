package com.example.domain.controller.res;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExampleTableItem {
  private Long id;
  private String name;
  private String createdAt;
  // Add other fields as needed to match ExampleTableDTO structure
}
