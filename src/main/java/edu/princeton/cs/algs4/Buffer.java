package edu.princeton.cs.algs4;

/**
 * 
 * Buffer() create an empty buffer void insert(char c) insert c at the cursor position char delete()
 * delete and return the character at the cursor void left(int k) move the cursor k positions to the
 * left void right(int k) move the cursor k positions to the right int size() number of characters
 * in the buffer
 * 
 * 
 */
public class Buffer {

  private Stack<Character> r;
  private Stack<Character> l;

  public Buffer() {
    r = new Stack<>();
    l = new Stack<>();

  }

  public int size() {
    return r.size() + l.size();

  }

  public void insert(char c) {
    l.push(c);
  }

  public char delete() {
    return r.pop();
  }

  public void left(int k) {
    while (k > 0 && !l.isEmpty()) {
      r.push(l.pop());
      k--;
    }
  }

  public void right(int k) {
    while (k > 0 && !r.isEmpty()) {
      l.push(r.pop());
      k--;
    }
  }

  public String toString() {

    StringBuilder s = new StringBuilder();
    for (char c : l)
      s.append("" + c);
    s.append("|");
    Stack<Character> temp = new Stack<>();
    while (!r.isEmpty())
      temp.push(r.pop());
    while (!temp.isEmpty()) {
      char c = temp.pop();
      s.append(c);
      r.push(c);
    }

    return s.toString();
  }

  public static void main(String[] args) {
    Buffer buffer = new Buffer();

    buffer.insert('A');
    buffer.insert('B');
    buffer.insert('C');
    StdOut.println(buffer); // Output: ABC|

    buffer.left(2);
    StdOut.println(buffer); // Output: A|BC

    buffer.insert('X');
    StdOut.println(buffer); // Output: AX|BC

    buffer.right(1);
    StdOut.println(buffer); // Output: AXB|C

    buffer.delete();
    StdOut.println(buffer); // Output: AXB|

    System.out.println("Buffer size: " + buffer.size()); // Output: 3

  }

}
