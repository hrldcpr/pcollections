/*
 * Copyright (c) 2026. All rights reserved.
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package org.pcollections.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.pcollections.PBag;
import org.pcollections.PCollectors;
import org.pcollections.PMap;
import org.pcollections.PSet;
import org.pcollections.PVector;

class PCollectorsTest {

  @Test
  void toVectorPreservesOrder() {
    PVector<Integer> vector = Stream.of(1, 2, 3, 2).collect(PCollectors.toVector());
    assertEquals(List.of(1, 2, 3, 2), new ArrayList<>(vector));
  }

  @Test
  void toSetDeduplicates() {
    PSet<String> set = Stream.of("a", "b", "a", "c").collect(PCollectors.toSet());
    assertEquals(3, set.size());
    assertTrue(set.contains("a"));
    assertTrue(set.contains("b"));
    assertTrue(set.contains("c"));
  }

  @Test
  void toBagKeepsDuplicates() {
    PBag<String> bag = Stream.of("a", "b", "a").collect(PCollectors.toBag());
    assertEquals(3, bag.size());
  }

  @Test
  void toMapUsesMappers() {
    PMap<String, Integer> map =
        Stream.of("a", "bb", "ccc")
            .collect(PCollectors.<String, String, Integer>toMap(s -> s, s -> s.length()));
    assertEquals(3, map.size());
    assertEquals(Integer.valueOf(2), map.get("bb"));
    assertEquals(Integer.valueOf(3), map.get("ccc"));
  }

  @Test
  void toMapRejectsDuplicateKeys() {
    assertThrows(
        IllegalStateException.class,
        () -> Stream.of("a", "a").collect(PCollectors.toMap(s -> s, s -> s.length())));
  }
}