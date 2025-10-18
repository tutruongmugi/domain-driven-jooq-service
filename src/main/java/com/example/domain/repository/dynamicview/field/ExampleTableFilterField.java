package com.example.domain.repository.dynamicview.field;

import static com.example.domain.jooq.generated.Tables.EXAMPLE_TABLE;

import com.example.domain.jooq.dynamicview.DynamicField;
import java.util.Map;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.jooq.Condition;
import org.jooq.Field;
import org.jooq.JoinType;
import org.jooq.Table;

public enum ExampleTableFilterField implements DynamicField<ExampleTableFilterField> {
  ID(EXAMPLE_TABLE.ID, "id", null),
  NAME(EXAMPLE_TABLE.NAME, "name", null),
  CREATED_AT(EXAMPLE_TABLE.CREATED_AT, "createdAt", null),
  UPDATED_AT(EXAMPLE_TABLE.UPDATED_AT, "updatedAt", null);

  private final Field<?> tableField;
  private final String alias;
  private final Map<Table<?>, ImmutablePair<JoinType, Condition>> joinTypeConditionMap;

  ExampleTableFilterField(
      Field<?> tableField,
      String alias,
      Map<Table<?>, ImmutablePair<JoinType, Condition>> joinTypeConditionMap) {
    this.tableField = tableField;
    this.alias = alias;
    this.joinTypeConditionMap = joinTypeConditionMap;
  }

  @Override
  public Field<?> getTableField() {
    return tableField;
  }

  @Override
  public String getAlias() {
    return alias;
  }

  @Override
  public Map<Table<?>, ImmutablePair<JoinType, Condition>> getJoinTypeConditionMap() {
    return joinTypeConditionMap;
  }

  public static ExampleTableFilterField getFieldByAlias(String alias) {
    for (ExampleTableFilterField field : values()) {
      if (field.getAlias().equals(alias)) {
        return field;
      }
    }
    throw new IllegalArgumentException("Unknown field alias: " + alias);
  }
}
