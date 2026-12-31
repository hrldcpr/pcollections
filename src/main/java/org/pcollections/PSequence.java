/*
 * Copyright (c) 2008 Harold Cooper. All rights reserved.
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package org.pcollections;

import java.util.Collection;
import java.util.List;

/**
 * An immutable, persistent indexed collection.
 *
 * @author harold
 * @param <E> the type of elements in this sequence
 */
public interface PSequence<E> extends PCollection<E>, List<E> {

  // @Override
  public PSequence<E> plus(E e);

  // @Override
  public PSequence<E> plusAll(Collection<? extends E> list);

  /**
   * @param i the index of the element to replace
   * @param e the replacement element
   * @return a sequence consisting of the elements of this with e replacing the element at index i.
   * @throws IndexOutOfBoundsException if {@code i < 0 || i >= size()}
   */
  public PSequence<E> with(int i, E e);

  /**
   * @param i the index at which to insert the element
   * @param e the element to insert
   * @return a sequence consisting of the elements of this with e inserted at index i.
   * @throws IndexOutOfBoundsException if {@code i < 0 || i > size()}
   */
  public PSequence<E> plus(int i, E e);

  /**
   * @param i the index at which to insert the elements
   * @param list the elements to insert
   * @return a sequence consisting of the elements of this with list inserted at index i.
   * @throws IndexOutOfBoundsException if {@code i < 0 || i > size()}
   */
  public PSequence<E> plusAll(int i, Collection<? extends E> list);

  /** Returns a sequence consisting of the elements of this without the first occurrence of e. */
  // @Override
  public PSequence<E> minus(Object e);

  // @Override
  public PSequence<E> minusAll(Collection<?> list);

  /**
   * @param i the index of the element to remove
   * @return a sequence consisting of the elements of this with the element at index i removed.
   * @throws IndexOutOfBoundsException if {@code i < 0 || i >= size()}
   */
  public PSequence<E> minus(int i);

  // @Override
  public PSequence<E> subList(int start, int end);

  @Deprecated
  boolean addAll(int index, Collection<? extends E> c);

  @Deprecated
  E set(int index, E element);

  @Deprecated
  void add(int index, E element);

  @Deprecated
  E remove(int index);
}
