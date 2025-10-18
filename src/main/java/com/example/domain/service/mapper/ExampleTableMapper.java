package com.example.domain.service.mapper;

import com.example.domain.controller.req.ExampleTableFilterRequest;
import com.example.domain.controller.req.ExampleTableInsertRequest;
import com.example.domain.controller.res.ExampleTableFilterResponse;
import com.example.domain.controller.res.ExampleTableItem;
import com.example.domain.service.dto.ExampleTableDTO;
import com.example.domain.service.dto.ExampleTableFilterDTO;
import com.example.domain.service.dto.ExampleTableFilterResultDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface ExampleTableMapper {
  ExampleTableMapper INSTANCE = Mappers.getMapper(ExampleTableMapper.class);

  ExampleTableDTO toDto(ExampleTableInsertRequest request);

  ExampleTableInsertRequest toRequest(ExampleTableDTO dto);

  ExampleTableFilterDTO toFilterDto(ExampleTableFilterRequest request);

  ExampleTableFilterResponse toFilterResponse(ExampleTableFilterResultDTO resultDTO);

  ExampleTableItem toItem(ExampleTableDTO dto);
}
