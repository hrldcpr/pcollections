/*
 * Copyright (c) 2026. All rights reserved.
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package org.pcollections.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.pcollections.AmortizedPQueue;
import org.pcollections.ConsPStack;
import org.pcollections.HashPMap;
import org.pcollections.HashTreePBag;
import org.pcollections.HashTreePMap;
import org.pcollections.HashTreePSet;
import org.pcollections.MapPBag;
import org.pcollections.MapPSet;
import org.pcollections.OrderedPSet;
import org.pcollections.TreePVector;

class OfFactoryMethodsTest {

  @Test
  void pvectorOfIsEmptyAndKeepsOrder() {
    assertTrue(TreePVector.of().isEmpty());

    TreePVector<String> vector = TreePVector.of("a", "b", "c");
    assertEquals(3, vector.size());
    assertEquals("a", vector.get(0));
    assertEquals("b", vector.get(1));
    assertEquals("c", vector.get(2));
    assertEquals(TreePVector.empty().plus("a").plus("b").plus("c"), vector);
  }

  @Test
  void psetOfDeduplicates() {
    assertTrue(HashTreePSet.of().isEmpty());

    MapPSet<String> set = HashTreePSet.of("a", "b", "a", "c");
    assertEquals(3, set.size());
    assertTrue(set.contains("a"));
    assertTrue(set.contains("b"));
    assertTrue(set.contains("c"));
  }

  @Test
  void pmapOfOverloads() {
    assertTrue(HashTreePMap.of().isEmpty());
    assertEquals(1, HashTreePMap.of("a", 1).size());

    HashPMap<String, Integer> two = HashTreePMap.of("a", 1, "b", 2);
    assertEquals(2, two.size());
    assertEquals(Integer.valueOf(2), two.get("b"));

    HashPMap<String, Integer> three = HashTreePMap.of("a", 1, "b", 2, "c", 3);
    assertEquals(3, three.size());
    assertEquals(Integer.valueOf(3), three.get("c"));
  }

  @Test
  void pmapOfEntries() {
    HashPMap<String, Integer> map =
        HashTreePMap.ofEntries(Map.entry("a", 1), Map.entry("b", 2), Map.entry("c", 3));
    assertEquals(3, map.size());
    assertEquals(Integer.valueOf(1), map.get("a"));
    assertEquals(Integer.valueOf(3), map.get("c"));
  }

  @Test
  void pstackOfKeepsOrder() {
    assertTrue(ConsPStack.of().isEmpty());
    assertEquals(List.of(1, 2, 3), new ArrayList<>(ConsPStack.of(1, 2, 3)));
  }

  @Test
  void pqueueOfIsFifo() {
    assertTrue(AmortizedPQueue.of().isEmpty());
    assertEquals(List.of("a", "b", "c"), new ArrayList<>(AmortizedPQueue.of("a", "b", "c")));
  }

  @Test
  void pbagOfKeepsDuplicates() {
    assertTrue(HashTreePBag.of().isEmpty());

    MapPBag<String> bag = HashTreePBag.of("a", "b", "a");
    assertEquals(3, bag.size());
  }

  @Test
  void porderedSetOfKeepsInsertionOrderAndDeduplicates() {
    assertTrue(OrderedPSet.of().isEmpty());
    assertEquals(List.of("c", "a", "b"), new ArrayList<>(OrderedPSet.of("c", "a", "b", "a")));
  }
}