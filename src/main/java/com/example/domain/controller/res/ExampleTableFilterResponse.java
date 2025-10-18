package com.example.domain.controller.res;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExampleTableFilterResponse {
  private List<ExampleTableItem> items;
  private Integer nextPage;
  private Long totalItem;
}
