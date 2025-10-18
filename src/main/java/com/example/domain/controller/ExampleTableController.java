package com.example.domain.controller;

import com.example.domain.controller.req.ExampleTableFilterRequest;
import com.example.domain.controller.req.ExampleTableInsertRequest;
import com.example.domain.controller.res.ExampleTableFilterResponse;
import com.example.domain.service.ExampleTableService;
import com.example.domain.service.dto.ExampleTableDTO;
import com.example.domain.service.dto.ExampleTableFilterDTO;
import com.example.domain.service.dto.ExampleTableFilterResultDTO;
import com.example.domain.service.mapper.ExampleTableMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/example-table")
public class ExampleTableController {
  private final ExampleTableService exampleTableService;
  private final ExampleTableMapper exampleTableMapper;

  public ExampleTableController(
      ExampleTableService exampleTableService, ExampleTableMapper exampleTableMapper) {
    this.exampleTableService = exampleTableService;
    this.exampleTableMapper = exampleTableMapper;
  }

  @PostMapping("/insert")
  public ResponseEntity<Void> insert(@Valid @RequestBody ExampleTableInsertRequest request) {
    ExampleTableDTO dto = exampleTableMapper.toDto(request);
    exampleTableService.insert(dto);
    return ResponseEntity.ok().build();
  }

  @PostMapping("/filter")
  public ResponseEntity<ExampleTableFilterResponse> filter(
      @Valid @RequestBody ExampleTableFilterRequest request) {
    ExampleTableFilterDTO filterDTO = exampleTableMapper.toFilterDto(request);
    ExampleTableFilterResultDTO resultDTO = exampleTableService.filter(filterDTO);
    ExampleTableFilterResponse response = exampleTableMapper.toFilterResponse(resultDTO);
    return ResponseEntity.ok(response);
  }
}
