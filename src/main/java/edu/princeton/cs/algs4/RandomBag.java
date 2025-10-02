package edu.princeton.cs.algs4;

import java.util.Iterator;

public class RandomBag<Item> implements Iterable<Item> {
  private final static int CAPACITY = 100;
  Item[] a;
  int N;
  
  
  public RandomBag() {
    a = (Item[])new Object[CAPACITY];
  }
  
  public boolean isEmpty() { return N == 0; }
  
  public int size() { return N;}
  
  public void add(Item item) {
    
    if(N < CAPACITY) {
      for(int i = N+1; i > 0; i--) {
        a[i] = a[i-1];
      }
      a[0] = item;
      N++;
    } else {
      StdOut.println("Bag is full!");
    }
      
      
    
  }
  
  public Iterator<Item> iterator() {return new RandomBagIterator();}
  
  private class RandomBagIterator implements Iterator<Item> {
      private int i = 0;
      public RandomBagIterator() {
        Item[] aux = (Item[]) new Object[size()];
        for(int i = 0 ; i < size(); i++)
          if(a[i] != null) aux[i] = a[i];
        a = aux;
        if(!isEmpty())
          StdRandom.shuffle(a);
        
      }
      
      public boolean hasNext() { return i < N; }
      public Item next() { return a[i++];}
      
  }
  
  public static void main(String[] args) {
    RandomBag<Integer> bag = new RandomBag<>();
    bag.add(1); bag.add(2); //1 2
    bag.add(3); bag.add(4); //1 2 3 4
    bag.add(5); bag.add(6); //1 2 3 4 5
    for(Integer i : bag)
      StdOut.print(i + " ");

  }

}
