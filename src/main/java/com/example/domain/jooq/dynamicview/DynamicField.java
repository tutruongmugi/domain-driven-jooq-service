package com.example.domain.jooq.dynamicview;

import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.jooq.Condition;
import org.jooq.Field;
import org.jooq.JoinType;
import org.jooq.Record;
import org.jooq.SelectQuery;
import org.jooq.Table;

public interface DynamicField<T extends DynamicField<T>> {
  Field<?> getTableField();

  String getAlias();

  Map<Table<?>, ImmutablePair<JoinType, Condition>> getJoinTypeConditionMap();

  default void addSelect(QueryView<T> queryView) {
    addSelect(queryView, this);
  }

  default void addSelect(QueryView<T> queryView, DynamicField<T> field) {
    SelectQuery<Record> query = queryView.getQuery();
    List<Field<?>> selectFields = query.getSelect();
    Field selectField = field.getTableField().as(field.getAlias());
    if (!selectFields.contains(selectField)) {
      query.addSelect(field.getTableField());
      field.addJoin(queryView);
    }
  }

  default void addJoin(QueryView<T> queryView) {
    Map<Table<?>, ImmutablePair<JoinType, Condition>> joinMap = getJoinTypeConditionMap();
    if (joinMap == null || joinMap.isEmpty()) {
      return;
    }
    for (Map.Entry<Table<?>, ImmutablePair<JoinType, Condition>> entry : joinMap.entrySet()) {
      Table<?> table = entry.getKey();
      if (!queryView.getJoinedTables().contains(table)) {
        queryView
            .getQuery()
            .addJoin(table, entry.getValue().getLeft(), entry.getValue().getRight());
        queryView.getJoinedTables().add(table);
      }
    }
  }
}
