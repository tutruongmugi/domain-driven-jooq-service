package com.example.domain.repository.builder;

import com.example.domain.repository.dynamicview.field.ExampleTableFilterField;
import com.example.domain.repository.dynamicview.query.ExampleTableQuery;
import java.util.Set;
import org.jooq.Condition;
import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.OrderField;
import org.jooq.Record;
import org.jooq.SelectQuery;

public class ExampleTableQueryBuilder {
  private final ExampleTableQuery query;

  public ExampleTableQueryBuilder(
      DSLContext dslContext, Set<ExampleTableFilterField> selectFields) {
    this.query = new ExampleTableQuery(dslContext, selectFields);
  }

  public ExampleTableQueryBuilder withConditions(Condition condition) {
    getSelectQuery().addConditions(condition);
    return this;
  }

  public ExampleTableQueryBuilder orderBy(OrderField<?>... fields) {
    getSelectQuery().addOrderBy(fields);
    return this;
  }

  public ExampleTableQueryBuilder limit(int offset, int pageSize) {
    getSelectQuery().addLimit(offset, pageSize);
    return this;
  }

  public ExampleTableQueryBuilder groupBy(Field<?>... fields) {
    getSelectQuery().addGroupBy(fields);
    return this;
  }

  public ExampleTableQuery build() {
    return query;
  }

  private SelectQuery<Record> getSelectQuery() {
    return query.getQuery();
  }
}
