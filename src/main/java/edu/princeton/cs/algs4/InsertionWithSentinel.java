package edu.princeton.cs.algs4;

import java.util.Comparator;

public class InsertionWithSentinel {

  private InsertionWithSentinel() {}

  public static void sort(Comparable[] a) {
    int N = a.length;
    int min = 0;
    int s = 1;
    
    // Add sentinel 
    for (; s < N; s++) {
      if (less(a[s], a[min]))
        min = s;
    }
    exch(a, min, 0);
    
    for(int i = 1; i < N;i++) {
      for(int j = i; less(a[j], a[j-1]); j--) {
        exch(a, j, j-1);
      }
    }

  }
  /***************************************************************************
   * Helper sorting functions.
   ***************************************************************************/

  // is v < w ?
  private static boolean less(Comparable v, Comparable w) {
    return v.compareTo(w) < 0;
  }

  // is v < w ?
  private static boolean less(Object v, Object w, Comparator comparator) {
    return comparator.compare(v, w) < 0;
  }

  // exchange a[i] and a[j]
  private static void exch(Object[] a, int i, int j) {
    Object swap = a[i];
    a[i] = a[j];
    a[j] = swap;
  }

  // exchange a[i] and a[j] (for indirect sort)
  private static void exch(int[] a, int i, int j) {
    int swap = a[i];
    a[i] = a[j];
    a[j] = swap;
  }


  
  // print array to standard output
  private static void show(Comparable[] a) {
      for (int i = 0; i < a.length; i++) {
          StdOut.println(a[i]);
      }
  }

  public static void main(String[] args) {
    Integer[] i = {3, 2, 1, 5, 4,5};
    InsertionWithSentinel.sort(i);
    
    show(i);
    
  }

}
