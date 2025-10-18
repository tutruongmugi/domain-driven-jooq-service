package com.example.domain.service;

import com.example.domain.service.dto.ExampleTableDTO;
import com.example.domain.service.dto.ExampleTableFilterDTO;
import com.example.domain.service.dto.ExampleTableFilterResultDTO;

public interface ExampleTableService {
  void insert(ExampleTableDTO dto);

  ExampleTableFilterResultDTO filter(ExampleTableFilterDTO filterDTO);
}
