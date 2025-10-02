package edu.princeton.cs.algs4;

/**
 * public class Steque<Item> Steque() boolean isEmpty() int size() void push() Item pop() void
 * enqueue(Item item)
 * 
 * 
 */

public class Steque<Item> {

  private Node<Item> first;
  private Node<Item> last;
  private int N;

  private static class Node<Item> {

    private Node<Item> next;
    private Item item;

  }

  public boolean isEmpty() {
    return N == 0;

  }

  public int size() {

    return N;

  }

  public void display() {
    StdOut.println("Steque content:");
    Node x = first;
    while (x != null) {
      StdOut.print(x.item + " -> ");
      x = x.next;
    }
    StdOut.println("null\n");
  }

  public void push(Item item) {

    if (isEmpty()) {
      first = new Node<>();
      first.item = item;
      last = first;
      N++;
    } else {

      Node<Item> oldNode = first;
      first = new Node<>();
      first.item = item;
      first.next = oldNode;
      N++;
    }
  }

  public Item pop() {
    if (isEmpty())
      return null;
    Item item = first.item;
    first = first.next;
    N--;
    return item;


  }

  public void enqueue(Item item) {

    if (isEmpty()) {
      last = new Node<>();
      last.item = item;
      first = last;
    } else {

      Node<Item> oldLast = last;
      last = new Node<>();
      last.item = item;
      oldLast.next = last;

    }
    N++;

  }

  public static void main(String[] args) {
    Steque<String> s = new Steque<String>();

    // add elements
    s.push("second"); // second -> null
    s.push("first"); // first -> second -> null

    // print the content of the steque
    s.display();

    // remove the first element
    StdOut.println(s.pop() + " was removed!\n"); // second -> null
    s.display();

    // add elements
    s.enqueue("last"); // second -> last -> null
    s.push("front"); // front -> second -> last -> null
    s.enqueue("end"); // front -> second -> last -> end -> null
    s.display();


  }



}

