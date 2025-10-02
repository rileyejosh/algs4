package edu.princeton.cs.algs4;

public class GeneralizedQueue<Item> {

  private Node<Item> first;
  private Node<Item> last;
  private int N;

  public GeneralizedQueue() {
    N = 0;
  }

  private static class Node<Item> {

    Node<Item> next;
    Item item;

  }

  public boolean isEmpty() {
    return N == 0;
  }

  public void insert(Item x) {

    if (isEmpty()) {

      last = new Node<Item>();
      last.item = x;
      first = last;
    } else {
      Node<Item> oldLast = last;
      last = new Node<Item>();
      last.item = x;
      oldLast.next = last;
    }
    N++;
  }
  
  public Item delete(int k) {
    
    if(isEmpty())
      return null;
    if(k == N) {
      
      Item i = first.item;
      first = first.next;
      N--;
      return i;
      
    }
    Node<Item> prev = first;
    for(Node<Item> x = first; x != null; x = x.next) {
      
        
      
    }
    return null;
    
  }

  public static void main(String[] args) {
     GeneralizedQueue<Integer> gq = new GeneralizedQueue<>();
     gq.insert(1);
     gq.insert(2);
     
  }

}
