/*
 * Copyright (c) 2008 Harold Cooper. All rights reserved.
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package org.pcollections.tests;

import static java.util.Arrays.asList;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import junit.framework.TestCase;
import org.pcollections.PVector;
import org.pcollections.TreePVector;

public class TreePVectorTest extends TestCase {

  /** Compares the behavior of java.util.LinkedList to the behavior of TreePVector. */
  public void testRandomlyAgainstJavaList() {
    PVector<Integer> pvec = TreePVector.empty();
    List<Integer> list = new LinkedList<Integer>();
    Random r = new Random(123);
    for (int i = 0; i < 1000; i++) {
      if (pvec.size() == 0 || r.nextBoolean()) { // add
        if (r.nextBoolean()) { // append
          Integer v = r.nextInt(10) > 0 ? r.nextInt() : null;

          assertEquals(list.contains(v), pvec.contains(v));

          list.add(v);
          pvec = pvec.plus(v);
        } else { // insert
          int k = r.nextInt(pvec.size() + 1);
          Integer v = r.nextInt(10) > 0 ? r.nextInt() : null;

          assertEquals(list.contains(v), pvec.contains(v));
          if (k < pvec.size()) assertEquals(list.get(k), pvec.get(k));

          list.add(k, v);
          pvec = pvec.plus(k, v);
        }
      } else if (r.nextBoolean()) { // replace
        int k = r.nextInt(pvec.size());
        Integer v = r.nextInt(10) > 0 ? r.nextInt() : null;
        list.set(k, v);
        pvec = pvec.with(k, v);
      } else { // remove a random element
        int j = r.nextInt(pvec.size()), k = 0;
        for (Integer e : pvec) {

          assertTrue(list.contains(e));
          assertTrue(pvec.contains(e));
          assertEquals(e, pvec.get(k));
          assertEquals(list.get(k), pvec.get(k));
          UtilityTest.assertEqualsAndHash(pvec, pvec.minus(k).plus(k, pvec.get(k)));
          UtilityTest.assertEqualsAndHash(pvec, pvec.plus(k, 10).minus(k));

          if (k == j) {
            list.remove(k);
            pvec = pvec.minus(k);
            k--; // indices are now smaller
            j = -1; // don't remove again
          }
          k++;
        }
      }

      // also try to remove a _totally_ random value:
      Integer v = r.nextInt(10) > 0 ? r.nextInt() : null;
      assertEquals(list.contains(v), pvec.contains(v));
      list.remove(v);
      pvec = pvec.minus(v);

      // and try out a non-Integer:
      String s = Integer.toString(r.nextInt());
      assertFalse(pvec.contains(s));
      pvec = pvec.minus(s);

      assertEquals(list.size(), pvec.size());
      UtilityTest.assertEqualsAndHash(list, pvec);

      UtilityTest.assertEqualsAndHash(pvec, TreePVector.from(pvec));
      UtilityTest.assertEqualsAndHash(TreePVector.empty(), pvec.minusAll(pvec));
      UtilityTest.assertEqualsAndHash(pvec, TreePVector.empty().plusAll(pvec));
      UtilityTest.assertEqualsAndHash(pvec, TreePVector.singleton(10).plusAll(1, pvec).minus(0));

      int end = r.nextInt(pvec.size() + 1), start = r.nextInt(end + 1);
      UtilityTest.assertEqualsAndHash(pvec.subList(start, end), list.subList(start, end));
    }
  }

  public void testPlusAllAppendsInOrder() {
    TreePVector<Integer> vector = TreePVector.from(asList(1, null, 2));
    assertSame(vector, vector.plusAll(Collections.emptyList()));
    assertEquals(asList(1, null, 2, null, 3, 3), vector.plusAll(asList(null, 3, 3)));
    assertEquals(asList(1, null, 2, 1, null, 2), vector.plusAll(vector));
    assertEquals(asList(1, null, 2), vector);
  }

  /** Compares minusAll() to java.util.List.removeAll(), with many equal elements. */
  public void testMinusAllRandomlyAgainstJavaList() {
    Random r = new Random(123);
    for (int i = 0; i < 1000; i++) {
      List<Integer> list = randomSmallValues(r);
      List<Integer> removed = randomSmallValues(r);
      PVector<Integer> pvec = TreePVector.from(list);

      PVector<Integer> actual = pvec.minusAll(removed);

      UtilityTest.assertEqualsAndHash(list, pvec); // unchanged
      if (!list.removeAll(removed)) assertSame(pvec, actual);
      UtilityTest.assertEqualsAndHash(list, actual);
    }
  }

  private static List<Integer> randomSmallValues(Random r) {
    List<Integer> list = new LinkedList<Integer>();
    for (int n = r.nextInt(10); n > 0; n--) list.add(r.nextInt(6) > 0 ? r.nextInt(6) : null);
    return list;
  }

  public void testMinusAllRemovesEveryOccurrence() {
    PVector<String> pvec = TreePVector.from(asList("a", "b", null, "a", "c", "a", "b", null));
    assertEquals(asList(null, "c", null), pvec.minusAll(asList("a", "b")));
    assertEquals(asList("b", "c", "b"), pvec.minusAll(asList("a", null)));
    // a collection that doesn't accept null:
    assertEquals(asList("b", null, "c", "b", null), pvec.minusAll(new TreeSet<>(asList("a"))));
  }

  public void testIterator() {
    UtilityTest.iteratorExceptions(TreePVector.empty().iterator());
    UtilityTest.iteratorExceptions(TreePVector.singleton(10).iterator());
  }

  public void testSubListStackOverflowRegression() {
    PVector<Integer> v = TreePVector.empty();
    for (int i = 0; i < 20000; i++) {
      v = v.plus(i);
    }

    PVector<Integer> head = v.subList(0, 10000);
    assertEquals(head.size(), 10000 - 0);

    PVector<Integer> tail = v.subList(10000, 20000);
    assertEquals(tail.size(), 20000 - 10000);

    PVector<Integer> u = v.subList(9000, 11000);
    assertEquals(u.size(), 11000 - 9000);
  }

  public void testNullValues() {
    assertEquals(
        TreePVector.from(asList("1", null, "3", null, "5")),
        TreePVector.empty().plus("1").plus(null).plus("3").plus(null).plus("5"));
  }
}
