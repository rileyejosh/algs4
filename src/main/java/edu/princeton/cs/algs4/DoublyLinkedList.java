package edu.princeton.cs.algs4;

public class DoublyLinkedList {

  static DoubleNode first;
  static DoubleNode last;
  static int N;

  private static class DoubleNode {

    DoubleNode next;
    DoubleNode prev;
    String item;

  }

  public static DoubleNode first() {
    return first;
  }

  public static DoubleNode last() {
    return last;
  }

  public static int size() {
    return N;
  }

  public static boolean isEmpty() {
    return N == 0;
  }

  public static void display() {
    if (isEmpty()) {
      StdOut.println("The list is empty!");
      return;
    }

    DoubleNode x = first;

    StdOut.println("Linked list:");
    while (x != null) {
      StdOut.print(x.item + " ");
      x = x.next;
    }
    StdOut.println("\n");
  }

  public static void insertFirst(String item) {

    DoubleNode oldFirst = first;
    first = new DoubleNode();
    first.item = item;
    first.next = oldFirst;
    if (isEmpty())
      last = first;
    else
      oldFirst.prev = first;
    N++;


  }

  public static void insertLast(String item) {

    DoubleNode oldLast = last;
    last = new DoubleNode();
    last.item = item;
    last.prev = oldLast;
    if (isEmpty())
      first = last;
    else
      oldLast.next = last;
    N++;

  }

  public static void removeFirst() {

    if (!isEmpty()) {

      if (size() == 1) {
        first = null;

      } else {

        first = first.next;
        first.prev = null;

      }
      N--;

    }

  }

  public static void removeLast() {

    if (!isEmpty()) {

      if (size() == 1) {
        last = null;
      } else {

        last = last.prev;
        last.next = null;

      }
      N--;


    }


  }

  public static void insertBefore(String k, String item) {

    if (isEmpty())
      return;
    if (first.item.equals(k)) {
      insertFirst(item);
      return;
    }
    DoubleNode x;
    for (x = first(); x != null; x = x.next) {
      if (x.item.equals(k)) {
        break;
      }

    }
    if (x != null) {
      DoubleNode newNode = new DoubleNode();
      newNode.item = item;
      newNode.next = x;
      newNode.prev = x.prev;
      x.prev.next = newNode;
      
      N++;
    }


  }

  public static void insertAfter(String k, String item) {
    if (isEmpty())
      return;
    if (last().item.equals(item)) {
      insertLast(item);
      return;
    }
    DoubleNode x;
    for (x = first(); x != null; x = x.next) {
      
      if(x.item.equals(k))
        break;

    }
    if(x != null) {
      DoubleNode newNode = new DoubleNode();
      newNode.item = item;
      newNode.next = x.next;
      newNode.prev = x;
      x.next = newNode;
      N++;
    }

  }
  
  public static void remove(String k) {
    
    if(isEmpty())
      return;
    if(first().item.equals(k)) {
      removeFirst();
      return;
    }
    if(last().item.equals(k)) {
      removeLast();
      return;
    }
    DoubleNode x;
    for( x = first(); x != null; x = x.next) {
      
      if(x.item.equals(k))
        break;
      
    }
    if(x != null) {
      
      DoubleNode prevNode = x.prev;
      DoubleNode nextNode = x.next;
      
      prevNode.next = nextNode;
      
      nextNode.prev = prevNode;
      N--;
      
    }
      
    
    
  }

  public static void main(String[] args) {
    DoublyLinkedList.insertFirst("a");
    DoublyLinkedList.insertFirst("b");
    DoublyLinkedList.insertFirst("c");
    DoublyLinkedList.insertLast("d");
    DoublyLinkedList.insertBefore("d", "e");
    DoublyLinkedList.insertAfter("c", "f");
    DoublyLinkedList.remove("e");

    
    display();

  }

}
