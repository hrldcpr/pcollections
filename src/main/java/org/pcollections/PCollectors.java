/*
 * Copyright (c) 2026. All rights reserved.
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package org.pcollections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;

/**
 * {@link Collector}s that accumulate stream elements into persistent collections.
 *
 * <pre>{@code
 * PVector<Integer> v = Stream.of(1, 2, 3).collect(PCollectors.toVector());
 * PSet<String> s = Stream.of("a", "b", "a").collect(PCollectors.toSet());
 * PMap<String, Integer> m = Stream.of("a", "bb").collect(PCollectors.toMap(s -> s, String::length));
 * }</pre>
 */
public final class PCollectors {

  private PCollectors() {}

  /** Collects the stream elements into a {@link PVector}, preserving encounter order. */
  public static <T> Collector<T, ?, PVector<T>> toVector() {
    return Collector.<T, ArrayList<T>, PVector<T>>of(
        ArrayList::new,
        (ArrayList<T> list, T element) -> list.add(element),
        (ArrayList<T> left, ArrayList<T> right) -> {
          left.addAll(right);
          return left;
        },
        (ArrayList<T> list) -> TreePVector.<T>empty().plusAll(list));
  }

  /** Collects the stream elements into a {@link PSet}, discarding duplicates. */
  public static <T> Collector<T, ?, PSet<T>> toSet() {
    return Collector.<T, HashSet<T>, PSet<T>>of(
        HashSet::new,
        (HashSet<T> set, T element) -> set.add(element),
        (HashSet<T> left, HashSet<T> right) -> {
          left.addAll(right);
          return left;
        },
        (HashSet<T> set) -> HashTreePSet.<T>empty().plusAll(set));
  }

  /** Collects the stream elements into a {@link PBag}, keeping duplicates. */
  public static <T> Collector<T, ?, PBag<T>> toBag() {
    return Collector.<T, ArrayList<T>, PBag<T>>of(
        ArrayList::new,
        (ArrayList<T> list, T element) -> list.add(element),
        (ArrayList<T> left, ArrayList<T> right) -> {
          left.addAll(right);
          return left;
        },
        (ArrayList<T> list) -> HashTreePBag.<T>empty().plusAll(list));
  }

  /**
   * Collects the stream elements into a {@link PMap} using the given key and value mappers.
   *
   * <p>Like {@link java.util.stream.Collectors#toMap(Function, Function)}, duplicate keys are
   * rejected with an {@link IllegalStateException}.
   */
  public static <T, K, V> Collector<T, ?, PMap<K, V>> toMap(
      final Function<? super T, ? extends K> keyMapper,
      final Function<? super T, ? extends V> valueMapper) {
    return Collector.<T, HashMap<K, V>, PMap<K, V>>of(
        HashMap::new,
        (HashMap<K, V> map, T element) -> {
          final K key = keyMapper.apply(element);
          final V value = valueMapper.apply(element);
          if (map.putIfAbsent(key, value) != null) {
            throw new IllegalStateException("Duplicate key: " + key);
          }
        },
        (HashMap<K, V> left, HashMap<K, V> right) -> {
          for (final Map.Entry<K, V> entry : right.entrySet()) {
            if (left.putIfAbsent(entry.getKey(), entry.getValue()) != null) {
              throw new IllegalStateException("Duplicate key: " + entry.getKey());
            }
          }
          return left;
        },
        (HashMap<K, V> map) -> HashTreePMap.<K, V>empty().plusAll(map));
  }
}