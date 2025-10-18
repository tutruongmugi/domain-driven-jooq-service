package com.example.domain.controller.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Request object for inserting into ExampleTable")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExampleTableInsertRequest {
  @NotBlank
  @Schema(description = "Name", example = "Test Name")
  private String name;

  @Schema(description = "Created At", example = "2025-10-18T12:00:00")
  private LocalDateTime createdAt;
  // Lombok will generate getters and setters
}
