package edu.princeton.cs.algs4;

import java.util.Iterator;

public class Deque<Item> implements Iterable<Item> {

  private DoubleNode<Item> first;
  private DoubleNode<Item> last;
  private int N;
  
  private static class DoubleNode<Item> {
    DoubleNode<Item> next;
    DoubleNode<Item> prev;
    Item item;
    
  }
  
  public boolean isEmpty() {
    return N == 0;
  }
  
  public int size() {
    
    return N;
    
  }
  
  public void pushLeft(Item item) {
    
    if(isEmpty()) {
      
      first = new DoubleNode<Item>();
      first.item = item;
      last = first;
      
    } else {
      
      DoubleNode<Item> oldFirst = first;
      first = new DoubleNode<Item>();
      first.item = item;
      first.next = oldFirst;
      oldFirst.prev = first;  
      
    }
    N++;
  }
   
  public void pushRight(Item item) {
    
    if(isEmpty()) {
      last = new DoubleNode<Item>();
      last.item = item;
      first = last;
    } else {
      
      DoubleNode<Item> oldLast = last;
      last = new DoubleNode<>();
      last.item = item;
      oldLast.next = last;
      last.prev = oldLast;
    }
    N++;
    
  }
  
  public Item popLeft() {
    
    if(isEmpty())
      return null;
    Item item = first.item;
    
    N--;
    
    if(isEmpty()) {
      
      first = null;
      last = null;
      return item;
      
    }
    
    first = first.next;
    first.prev = null;
    
    return item;
    
    
  }
  
  public Item popRight() {
    if(isEmpty())
      return null;
    
    Item item = last.item;
    N--;
    if(isEmpty()) {
      
      last = null;
      first = null;
      return item;
    }
    last = last.prev;
    last.next = null;
    return item;

    
  }
  
  public Iterator<Item> iterator() { return new DequeIterator(); }
  
  private class DequeIterator implements Iterator<Item> {
    
    private DoubleNode<Item> current = first;
    
    @Override
    public boolean hasNext() { return current != null;}
    
    @Override
    public Item next() {
      
      Item item = current.item;
      current = current.next;
      return item;
      
    }
    
  }
  
  
  public static void main(String[] args) {
      //create the deque
      Deque<String> d = new Deque<String>();
      
      //add elements
      d.pushRight("one");   //one
      d.pushRight("two");   //one two
      d.pushLeft("three"); //one two three
      d.pushRight("first");  //first one two three
      while(d.size() > 0)
        StdOut.print(d.popRight() + " ");
      StdOut.println();
      StdOut.println(d.size());
      
  }

}
