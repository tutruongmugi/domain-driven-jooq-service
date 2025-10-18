package com.example.domain.jooq.dynamicview;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.jooq.DSLContext;
import org.jooq.Record;
import org.jooq.SelectQuery;
import org.jooq.Table;

@Getter
@Setter
public abstract class QueryView<T extends DynamicField<T>> {
  private DSLContext dslContext;
  private Set<T> selectFields;
  private SelectQuery<Record> query;
  private List<Table<?>> joinedTables = new ArrayList<>();
  private Table<?> baseTable;
  private Map<Object, Object> additionalData = new HashMap<>();

  protected void buildQuery() {
    for (T field : selectFields) {
      field.addSelect(this);
    }
  }

  public SelectQuery<Record> getQuery() {
    if (query == null) {
      query = dslContext.selectQuery();
      query.addFrom(baseTable);
    }
    return query;
  }

  public SelectQuery<Record> getQuery(int offset, int pageSize) {
    SelectQuery<Record> q = getQuery();
    q.addLimit(offset, pageSize);
    return q;
  }
}
