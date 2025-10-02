package edu.princeton.cs.algs4;

import java.util.NoSuchElementException;


public class CircularQueue<Item> {

  Node<Item> last;
  int N;
  
  private static class Node<Item> {
    
    Item item;
    Node<Item> next;
    
  }
  
  public boolean isEmpty()
  {   return N == 0;  }
  
  public Node<Item> last()
  {   return last;    }
  
  public int size()
  {   return N;   }
  
  /**
   * Adds the item to this queue.
   *
   * @param  item the item to add
   */
  public void enqueue(Item item) {
    
      if(isEmpty()) {
        
        last = new Node<Item>();
        last.item = item;
        last.next = last;
        N++;
        
      } else {
    
        Node<Item> oldlast = last;
        last = new Node<Item>();
        last.item = item;
        last.next = oldlast.next;
        oldlast.next = last;
        N++;
      }
  }

  /**
   * Removes and returns the item on this queue that was least recently added.
   *
   * @return the item on this queue that was least recently added
   * @throws NoSuchElementException if this queue is empty
   */
  public Item dequeue() {
      if (isEmpty()) throw new NoSuchElementException("Queue underflow");
      Item item = last.next.item;
      last = last.next.next;
      N--;
      if (isEmpty()) last = null;   // to avoid loitering
      return item;
  }
  
  public static void main(String[] args) {
    
    CircularQueue<String> q = new CircularQueue<>();
    q.enqueue("a");
    q.enqueue("b");
    q.enqueue("c");
    //StdOut.println(q.dequeue());
    StdOut.println(q.size());
    StdOut.println(q.last.next.item);
    

  }

}
