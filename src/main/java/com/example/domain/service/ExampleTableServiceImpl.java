package com.example.domain.service;

import com.example.domain.repository.ExampleTableRepository;
import com.example.domain.service.dto.ExampleTableDTO;
import com.example.domain.service.dto.ExampleTableFilterDTO;
import com.example.domain.service.dto.ExampleTableFilterResultDTO;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ExampleTableServiceImpl implements ExampleTableService {
  private final ExampleTableRepository exampleTableRepository;

  public ExampleTableServiceImpl(ExampleTableRepository exampleTableRepository) {
    this.exampleTableRepository = exampleTableRepository;
  }

  @Override
  public void insert(ExampleTableDTO dto) {
    exampleTableRepository.insert(dto);
  }

  @Override
  public ExampleTableFilterResultDTO filter(ExampleTableFilterDTO filterDTO) {
    int pageSizePlusOne = filterDTO.getPageSize() + 1;
    boolean totalRequired = filterDTO.isTotalRequired();
    List<ExampleTableDTO> items = exampleTableRepository.filter(filterDTO, pageSizePlusOne);
    boolean hasNext = items.size() == pageSizePlusOne;
    if (hasNext) {
      items = items.subList(0, filterDTO.getPageSize());
    }
    Integer nextPage = hasNext ? filterDTO.getPage() + 1 : null;
    Long totalItem = null;
    if (totalRequired) {
      totalItem = exampleTableRepository.count(filterDTO);
    }
    ExampleTableFilterResultDTO result = new ExampleTableFilterResultDTO();
    result.setItems(items);
    result.setNextPage(nextPage);
    result.setTotalItem(totalItem);
    return result;
  }
}
