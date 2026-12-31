/*
 * Copyright (c) 2026. All rights reserved.
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package org.pcollections;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/**
 * Utility methods for converting (possibly nested) Java collections into their persistent
 * counterparts.
 *
 * <p>{@link #deepCopy(Object)} recursively converts a Java {@link Map} into a {@link PMap}, a Java
 * {@link Set} into a {@link PSet}, and any other {@link Collection} (for example a {@link
 * java.util.List}) into a {@link PVector}, preserving iteration order. Nested collections are
 * converted recursively; values that are not collections are returned unchanged.
 *
 * <p>Because the element type may change during conversion (for example a nested {@code List}
 * becomes a {@code PVector}), the result is typed as {@link Object}; callers can check the runtime
 * type ({@code PVector}, {@code PSet} or {@code PMap}) and cast accordingly.
 */
public final class PCollections {

  private PCollections() {}

  /**
   * Recursively converts {@code value} into its persistent equivalent.
   *
   * @param value the value to convert; may be {@code null}
   * @return a {@link PMap} for a {@link Map}, a {@link PSet} for a {@link Set}, a {@link PVector}
   *     for any other {@link Collection}, or {@code value} unchanged otherwise
   */
  public static Object deepCopy(final Object value) {
    if (value instanceof Map) {
      return deepCopyMap((Map<?, ?>) value);
    }
    if (value instanceof Set) {
      return deepCopySet((Set<?>) value);
    }
    if (value instanceof Collection) {
      return deepCopyCollection((Collection<?>) value);
    }
    return value;
  }

  private static PMap<Object, Object> deepCopyMap(final Map<?, ?> map) {
    PMap<Object, Object> result = HashTreePMap.empty();
    for (final Map.Entry<?, ?> entry : map.entrySet()) {
      result = result.plus(deepCopy(entry.getKey()), deepCopy(entry.getValue()));
    }
    return result;
  }

  private static PSet<Object> deepCopySet(final Collection<?> set) {
    PSet<Object> result = HashTreePSet.empty();
    for (final Object element : set) {
      result = result.plus(deepCopy(element));
    }
    return result;
  }

  private static PVector<Object> deepCopyCollection(final Collection<?> collection) {
    PVector<Object> result = TreePVector.empty();
    for (final Object element : collection) {
      result = result.plus(deepCopy(element));
    }
    return result;
  }
}