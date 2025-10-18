package com.example.domain.repository.dynamicview.query;

import static com.example.domain.jooq.generated.Tables.EXAMPLE_TABLE;

import com.example.domain.jooq.dynamicview.QueryView;
import com.example.domain.repository.dynamicview.field.ExampleTableFilterField;
import java.util.Set;
import org.jooq.DSLContext;

public class ExampleTableQuery extends QueryView<ExampleTableFilterField> {
  public ExampleTableQuery(DSLContext dslContext, Set<ExampleTableFilterField> selectFields) {
    setDslContext(dslContext);
    setSelectFields(selectFields);
    setBaseTable(EXAMPLE_TABLE);
    buildQuery();
  }
}
