package edu.princeton.cs.algs4;

import java.util.Comparator;

public class InsertionInt {
  public static void sort(int[] a) {
    int N = a.length;
    for (int i = 1; i < N; i++) {
      for (int j = i; j > 0 && a[j] < a[j - 1]; j--) {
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
    int[] arr =  {
        1, 2, 3, 4, 5, 
        6, 7, 8, 10, 9,   // Here, 9 is out of order
        11, 12, 13, 14, 15, 
        16, 17, 18, 20, 19, // Here, 19 is out of order
        21, 22, 23, 24, 25,
        30, 29, 28, 27, 26, // Here, 30 is followed by a descending sequence
        31, 32, 33, 34, 35,
        40, 39, 38, 37, 36, // Another descending sequence
        41, 42, 43, 44, 45,
        // ... continue with this pattern until you reach the desired size
    };
    Stopwatch timer = new Stopwatch();
    
    InsertionInt.sort(arr);
    
    StdOut.print(timer.elapsedTime());
    
  }

}
