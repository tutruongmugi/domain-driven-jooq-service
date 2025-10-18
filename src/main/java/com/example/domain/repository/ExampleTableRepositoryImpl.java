package com.example.domain.repository;

import com.example.domain.jooq.generated.tables.ExampleTable;
import com.example.domain.repository.builder.ExampleTableQueryBuilder;
import com.example.domain.repository.dynamicview.field.ExampleTableFilterField;
import com.example.domain.repository.dynamicview.query.ExampleTableQuery;
import com.example.domain.service.dto.ExampleTableDTO;
import com.example.domain.service.dto.ExampleTableFilterDTO;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;

@Repository
public class ExampleTableRepositoryImpl implements ExampleTableRepository {
  private final DSLContext dsl;

  public ExampleTableRepositoryImpl(DSLContext dsl) {
    this.dsl = dsl;
  }

  @Override
  public void insert(ExampleTableDTO dto) {
    dsl.insertInto(ExampleTable.EXAMPLE_TABLE)
        .set(ExampleTable.EXAMPLE_TABLE.NAME, dto.getName())
        .set(ExampleTable.EXAMPLE_TABLE.CREATED_AT, dto.getCreatedAt())
        .execute();
  }

  @Override
  public List<ExampleTableDTO> filter(ExampleTableFilterDTO filterDTO, int limit) {
    Set<ExampleTableFilterField> selectFields = getSelectFields(filterDTO);
    int offset = (filterDTO.getPage() - 1) * filterDTO.getPageSize();
    ExampleTableQuery query =
        new ExampleTableQueryBuilder(dsl, selectFields).limit(offset, limit).build();
    return query.getQuery().fetchInto(ExampleTableDTO.class);
  }

  private Set<ExampleTableFilterField> getSelectFields(ExampleTableFilterDTO filterDTO) {
    Set<String> returnFields = filterDTO.getReturnField().getFieldList();
    if (CollectionUtils.isEmpty(returnFields)) {
      return Arrays.stream(ExampleTableFilterField.values()).collect(Collectors.toSet());
    }
    return returnFields.stream()
        .map(ExampleTableFilterField::getFieldByAlias)
        .collect(Collectors.toSet());
  }

  @Override
  public long count(ExampleTableFilterDTO filterDTO) {
    // Add your own filter conditions as needed
    return dsl.fetchCount(ExampleTable.EXAMPLE_TABLE);
  }
}
