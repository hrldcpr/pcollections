/*
 * Licensed under the MIT License.
 * See LICENSE file in the project root for full license information.
 */

package org.pcollections.benchmark;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.pcollections.IntTreePMap;
import org.pcollections.MapPSet;

@State(Scope.Thread)
@Fork(2)
public class IntTreeSetBenchmark {
  @Param({"16", "4096"})
  public int leftSize;

  @Param({"16", "4096"})
  public int rightSize;

  private MapPSet<Integer> left;
  private MapPSet<Integer> right;

  @Setup
  public void setup() {
    left = MapPSet.from(IntTreePMap.empty());
    right = MapPSet.from(IntTreePMap.empty());
    for (int i = 0; i < leftSize; i++) left = left.plus(2 * i);
    for (int i = 0; i < rightSize; i++) right = right.plus(i);
  }

  @Benchmark
  public MapPSet<Integer> union() {
    return left.plusAll(right);
  }

  @Benchmark
  public MapPSet<Integer> difference() {
    return left.minusAll(right);
  }
}
