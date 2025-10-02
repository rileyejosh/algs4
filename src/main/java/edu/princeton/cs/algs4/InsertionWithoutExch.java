package edu.princeton.cs.algs4;

import java.util.Comparator;

public class InsertionWithoutExch {

  public static void sort(Comparable[] a) {
    int N = a.length;
    for (int i = 1; i < N; i++)
    {
        //save the value of current entry
        Comparable temp = a[i];
        int j = i;
        for (j = i; j > 0 && less(temp, a[j-1]); j--)
            a[j] = a[j-1]; //move the larger entry one position to the right
        //put saved entry at the index of last value of j
        a[j] = temp;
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
    Integer[] i = {0,1,0,3,12};
    InsertionWithoutExch.sort(i);
    
    show(i);

  }

}
