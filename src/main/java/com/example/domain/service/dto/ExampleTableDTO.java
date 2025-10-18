package com.example.domain.service.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExampleTableDTO {
  private Long id;
  private String name;
  private LocalDateTime createdAt;
  // Lombok will generate getters and setters
}
