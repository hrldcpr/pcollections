/*
 * Copyright (c) 2026. All rights reserved.
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package org.pcollections.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.pcollections.PCollections;
import org.pcollections.PMap;
import org.pcollections.PSet;
import org.pcollections.PVector;

class PCollectionsDeepCopyTest {

  @Test
  void deepCopyNestedMapAndList() {
    Map<String, Object> meta = new LinkedHashMap<>();
    meta.put("publicationYear", 1987);

    List<String> authors = new ArrayList<>(List.of("alan-moore", "dave-gibbons"));

    Map<String, Object> book = new LinkedHashMap<>();
    book.put("isbn", "978-1779501127");
    book.put("authors", authors);
    book.put("meta", meta);

    Object result = PCollections.deepCopy(book);

    assertTrue(result instanceof PMap);
    PMap<?, ?> pmap = (PMap<?, ?>) result;
    assertEquals("978-1779501127", pmap.get("isbn"));

    assertTrue(pmap.get("authors") instanceof PVector);
    assertEquals(
        List.of("alan-moore", "dave-gibbons"),
        new ArrayList<>((PVector<?>) pmap.get("authors")));

    assertTrue(pmap.get("meta") instanceof PMap);
    assertEquals(1987, ((PMap<?, ?>) pmap.get("meta")).get("publicationYear"));
  }

  @Test
  void deepCopySet() {
    Set<Object> set = new LinkedHashSet<>();
    set.add("a");
    set.add("b");
    set.add("a");

    Object result = PCollections.deepCopy(set);
    assertTrue(result instanceof PSet);
    assertEquals(2, ((PSet<?>) result).size());
    assertTrue(((PSet<?>) result).contains("a"));
    assertTrue(((PSet<?>) result).contains("b"));
  }

  @Test
  void deepCopyPlainListPreservesOrder() {
    Object result = PCollections.deepCopy(new ArrayList<>(List.of(3, 1, 2)));
    assertTrue(result instanceof PVector);
    assertEquals(List.of(3, 1, 2), new ArrayList<>((PVector<?>) result));
  }

  @Test
  void deepCopyScalarIsUnchanged() {
    assertEquals(Integer.valueOf(42), PCollections.deepCopy(42));
    assertEquals("x", PCollections.deepCopy("x"));
  }
}