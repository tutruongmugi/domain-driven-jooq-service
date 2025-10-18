package com.example.domain.service.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExampleTableFilterResultDTO {
  private List<ExampleTableDTO> items;
  private Integer nextPage;
  private Long totalItem;
}
