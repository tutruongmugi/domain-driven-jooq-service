package com.example.domain.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.util.Set;

public class FieldProjectionUtil {
  private static final ObjectMapper objectMapper = new ObjectMapper();

  public static <T> Map<String, Object> applyFieldSelection(T object, Set<String> fields) {
    if (fields == null || fields.isEmpty()) {
      return objectMapper.convertValue(object, Map.class);
    }
    Map<String, Object> fullMap = objectMapper.convertValue(object, Map.class);
    fullMap.keySet().retainAll(fields);
    return fullMap;
  }
}
