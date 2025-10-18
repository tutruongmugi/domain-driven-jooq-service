package com.example.domain.controller.req;

import com.example.domain.dto.ExampleProjectionFieldInputDTO;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExampleTableFilterRequest {
  @NotNull
  @Min(1)
  private int page;

  @NotNull
  @Min(1)
  private int pageSize;

  private boolean totalRequired;

  private ExampleProjectionFieldInputDTO returnField;
}
