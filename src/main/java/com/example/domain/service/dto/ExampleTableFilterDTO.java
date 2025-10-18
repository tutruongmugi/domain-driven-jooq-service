package com.example.domain.service.dto;

import com.example.domain.dto.ExampleProjectionFieldInputDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExampleTableFilterDTO {
  private int page;
  private int pageSize;
  private boolean totalRequired;
  private ExampleProjectionFieldInputDTO returnField;
  ;
}
