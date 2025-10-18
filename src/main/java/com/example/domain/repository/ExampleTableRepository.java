package com.example.domain.repository;

import com.example.domain.service.dto.ExampleTableDTO;
import com.example.domain.service.dto.ExampleTableFilterDTO;
import java.util.List;

public interface ExampleTableRepository {
  void insert(ExampleTableDTO dto);

  List<ExampleTableDTO> filter(ExampleTableFilterDTO filterDTO, int limit);

  long count(ExampleTableFilterDTO filterDTO);
}
