/*
 * Copyright (c) 2008 Harold Cooper. All rights reserved.
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package org.pcollections;

import java.util.Map;
import java.util.Map.Entry;

/**
 * A static convenience class for creating efficient persistent maps.
 *
 * <p>This class simply creates HashPMaps backed by IntTreePMaps.
 *
 * @author harold
 */
public final class HashTreePMap {
  // not instantiable (or subclassable):
  private HashTreePMap() {}

  private static final HashPMap<Object, Object> EMPTY =
      HashPMap.empty(IntTreePMap.<PSequence<Entry<Object, Object>>>empty());

  /**
   * @param <K>
   * @param <V>
   * @return an empty map
   */
  @SuppressWarnings("unchecked")
  public static <K, V> HashPMap<K, V> empty() {
    return (HashPMap<K, V>) EMPTY;
  }

  /**
   * @param <K>
   * @param <V>
   * @param key
   * @param value
   * @return empty().plus(key, value)
   */
  public static <K, V> HashPMap<K, V> singleton(final K key, final V value) {
    return HashTreePMap.<K, V>empty().plus(key, value);
  }

  /**
   * @param <K>
   * @param <V>
   * @return an empty map (same as {@link #empty()})
   */
  public static <K, V> HashPMap<K, V> of() {
    return empty();
  }

  /** @return a map containing the single given entry */
  public static <K, V> HashPMap<K, V> of(final K k1, final V v1) {
    return HashTreePMap.<K, V>empty().plus(k1, v1);
  }

  /** @return a map containing the two given entries */
  public static <K, V> HashPMap<K, V> of(final K k1, final V v1, final K k2, final V v2) {
    return HashTreePMap.<K, V>empty().plus(k1, v1).plus(k2, v2);
  }

  /** @return a map containing the three given entries */
  public static <K, V> HashPMap<K, V> of(
      final K k1, final V v1, final K k2, final V v2, final K k3, final V v3) {
    return HashTreePMap.<K, V>empty().plus(k1, v1).plus(k2, v2).plus(k3, v3);
  }

  /** @return a map containing the four given entries */
  public static <K, V> HashPMap<K, V> of(
      final K k1,
      final V v1,
      final K k2,
      final V v2,
      final K k3,
      final V v3,
      final K k4,
      final V v4) {
    return HashTreePMap.<K, V>empty().plus(k1, v1).plus(k2, v2).plus(k3, v3).plus(k4, v4);
  }

  /** @return a map containing the five given entries */
  public static <K, V> HashPMap<K, V> of(
      final K k1,
      final V v1,
      final K k2,
      final V v2,
      final K k3,
      final V v3,
      final K k4,
      final V v4,
      final K k5,
      final V v5) {
    return HashTreePMap.<K, V>empty()
        .plus(k1, v1)
        .plus(k2, v2)
        .plus(k3, v3)
        .plus(k4, v4)
        .plus(k5, v5);
  }

  /**
   * @param <K>
   * @param <V>
   * @param entries
   * @return a map containing the given entries
   */
  @SafeVarargs
  public static <K, V> HashPMap<K, V> ofEntries(final Entry<? extends K, ? extends V>... entries) {
    HashPMap<K, V> map = empty();
    for (final Entry<? extends K, ? extends V> entry : entries) {
      map = map.plus(entry.getKey(), entry.getValue());
    }
    return map;
  }

  /**
   * @param <K>
   * @param <V>
   * @param map
   * @return empty().plusAll(map)
   */
  public static <K, V> HashPMap<K, V> from(final Map<? extends K, ? extends V> map) {
    return HashTreePMap.<K, V>empty().plusAll(map);
  }
}
