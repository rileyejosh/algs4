package edu.princeton.cs.algs4;

import java.util.Iterator;


public class ResizingArrayDeque<Item> implements Iterable<Item>{

  // initial capacity of underlying resizing array
  private static final int INIT_CAPACITY = 8;

  Item[] a;
  int N;

  public ResizingArrayDeque() {
    a = (Item[]) new Object[INIT_CAPACITY];
    N = 0;

  }

  public boolean isEmpty() {
    return N == 0;
  }

  public int size() {
    return N;
  }

  private void resize() {

    Item[] aux = (Item[]) new Object[2 * a.length];
    for (int i = 0; i < a.length; i++)
      aux[i] = a[i];
    a = aux;


  }

  public void pushLeft(Item item) {

    if (size() == a.length)
      resize();

    for (int i = size() + 1; i > 0; i--) {
      a[i] = a[i - 1];

    }

    a[0] = item;

    N++;

  }

  public void pushRight(Item item) {

    if (size() == a.length)
      resize();

    a[size()] = item;
    N++;

  }

  public Item popLeft() {

    if (isEmpty())
      return null;
    Item item = a[0];
    for (int i = 1; i < size(); i++)
      a[i - 1] = a[i];
    N--;
    return item;

  }
  
  public Item popRight() {
    
    if(isEmpty())
      return null;
    Item item = a[--N];
    a[N] = null;
    N--;
    return item;
  }

  public Iterator<Item> iterator() { return new DequeIterator(); }
  
  private class DequeIterator implements Iterator<Item> {
    
    private int i = 0;
    
    public boolean hasNext() { return i < N; }
    
    public Item next() { return a[i++];}
    
    
  }

  public void display()
  {
      if (isEmpty())
      {
          StdOut.println("The deque is empty!");
          return;
      }
      
      //create an iterator
      Iterator<Item> it = this.iterator();
      
      //print current content
      StdOut.println("Deque content:");
      while (it.hasNext())
          StdOut.print(it.next() + " ");
      StdOut.println("\n");   
  }
  
  public static void main(String[] args)
  {
      //create an instance of ResizingArrayDeque with capacity of 3
      ResizingArrayDeque<String> d = new ResizingArrayDeque<String>();
      
      //add items
      d.pushLeft("one");   //one
      d.pushLeft("two");   //two one
      d.pushLeft("three"); //three two one
      
      StdOut.printf("Space occupied:\n%d\n\n", d.size());
      d.display();
      
      d.pushRight("zero"); //three two one zero
      d.pushLeft("four");  //four three two one zero
      
      StdOut.printf("Space occupied:\n%d\n\n", d.size());
      d.display();
      
      d.popRight(); //four three two one
      d.popLeft();  //three two one
      
      StdOut.printf("Space occupied:\n%d\n\n", d.size());
      d.display();
  }

}
