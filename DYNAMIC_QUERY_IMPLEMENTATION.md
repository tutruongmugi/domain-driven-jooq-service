# Dynamic Query Implementation Guide

## Overview
This implementation provides a flexible, type-safe dynamic query builder for jOOQ with support for:
- Dynamic field selection
- Automatic join management
- Fluent builder pattern
- Pagination support

## Components

### 1. ExampleProjectionFieldInputDTO
**Location**: `com.example.domain.dto.ExampleProjectionFieldInputDTO`
- Accepts field list from API requests
- Contains `Set<String> fieldList`

### 2. DynamicField Interface
**Location**: `com.example.domain.jooq.dynamicview.DynamicField`
- Core interface for dynamic field behavior
- Methods:
  - `Field<?> getTableField()` - Returns jOOQ field
  - `String getAlias()` - Returns field alias
  - `Map<Table<?>, ImmutablePair<JoinType, Condition>> getJoinTypeConditionMap()` - Returns join config
  - `void addSelect(QueryView<T>)` - Adds field to select (delegates to full method)
  - `void addSelect(QueryView<T>, DynamicField<T>)` - Adds field with duplicate check and joins
  - `void addJoin(QueryView<T>)` - Adds required joins with duplicate check

### 3. QueryView Abstract Class
**Location**: `com.example.domain.jooq.dynamicview.QueryView`
- Generic base class for query building
- Manages: DSLContext, selectFields, query, joinedTables, baseTable, additionalData
- Key methods:
  - `buildQuery()` - Iterates selectFields and calls addSelect
  - `getQuery()` - Lazy initialization of SelectQuery
  - `getQuery(offset, pageSize)` - Returns paginated query

### 4. ExampleTableFilterField Enum
**Location**: `com.example.domain.repository.dynamicview.field.ExampleTableFilterField`
- Implements `DynamicField<ExampleTableFilterField>`
- Fields: ID, NAME, CREATED_AT, UPDATED_AT
- Static method: `getFieldByAlias(String)` - Lookup field by alias

### 5. ExampleTableQuery
**Location**: `com.example.domain.repository.dynamicview.query.ExampleTableQuery`
- Extends `QueryView<ExampleTableFilterField>`
- Initializes with EXAMPLE_TABLE as base table
- Calls buildQuery() in constructor

### 6. ExampleTableQueryBuilder
**Location**: `com.example.domain.repository.builder.ExampleTableQueryBuilder`
- Builder pattern for fluent query construction
- Methods:
  - `withConditions(Condition)` - Adds WHERE conditions
  - `orderBy(OrderField<?>...)` - Adds ORDER BY
  - `limit(int)` - Adds LIMIT
  - `groupBy(Field<?>...)` - Adds GROUP BY
  - `build()` - Returns configured query

## Usage Example

```java
// 1. API receives request with field selection
ExampleTableFilterRequest request = new ExampleTableFilterRequest();
request.setReturnField(new ExampleProjectionFieldInputDTO(Set.of("id", "name")));

// 2. RepositoryImpl converts aliases to enum fields
Set<ExampleTableFilterField> fields = request.getReturnField()
    .getFieldList()
    .stream()
    .map(ExampleTableFilterField::getFieldByAlias)
    .collect(Collectors.toSet());

// 3. Build query with conditions
ExampleTableQuery query = new ExampleTableQueryBuilder(dslContext, fields)
    .withConditions(EXAMPLE_TABLE.NAME.like("%test%"))
    .orderBy(EXAMPLE_TABLE.CREATED_AT.desc())
    .limit(10)
    .build();

// 4. Execute query
int offset = (request.getPage() - 1) * request.getPageSize();
Result<Record> result = query.getQuery(offset, request.getPageSize()).fetch();
```

## Key Features

### Duplicate Prevention
- **Field Selection**: Checks `query.getSelect()` before adding fields
- **Joins**: Checks `joinedTables` list before adding joins

### Lazy Initialization
- Query is created only when `getQuery()` is first called
- Base table is automatically added via `addFrom(baseTable)`

### Type Safety
- Generic type `T extends DynamicField<T>` ensures compile-time safety
- Enum-based field definitions prevent invalid field references

### Extensibility
- Easy to add new fields to ExampleTableFilterField enum
- Easy to create new QueryView implementations for other tables
- Join configuration stored in enum for complex queries

## Dependencies Added
- Apache Commons Lang3 3.14.0 (for ImmutablePair)
