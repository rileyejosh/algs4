package edu.princeton.cs.algs4;

public class BinarySearchRecursion {
  public static int rank(int key, int[] a) {
    return rank(key, a, 0, a.length - 1, 0);
  }

  public static int rank(int key, int[] a, int lo, int hi, int depth) { // Index of key in a[], if present, is
     depth++;
     StdOut.println(" ".repeat(depth) + "lo=" + lo + ", hi=" + hi);
// not smaller than lo
    // and not larger than hi.
    if (lo > hi)
      return -1;
    int mid = lo + (hi - lo) / 2;
    if (key < a[mid])
      return rank(key, a, lo, mid - 1, depth);
    else if (key > a[mid])
      return rank(key, a, mid + 1, hi, depth);
    else
      return mid;
  }
  
  public static void main(String[] args) {
    int[] a = {0,1,2,3,75, 77, 99};
    
    int key = 77;
    
    rank(key, a);
  }
}
