package edu.princeton.cs.algs4;


public class LinkedList {

  Node first;
  Node last;
  int N;

  private class Node {
    String item;
    Node next;

  }

  public void delete(int k) {

    if (k == 1) {
      first = first.next;
      return;
    }
    Node prev = first;
    int count = 1;

    for (Node x = first; x != null; x = x.next) {
      if (count == k) {

        prev.next = x.next;
        N--;
        break;

      } else {

        prev = x;
        count++;
      }


    }


  }
  
  

  public void add(String item) {
    Node oldlast = last;
    last = new Node();
    last.item = item;
    last.next = null;
    if (N == 0)
      first = last;
    else
      oldlast.next = last;
    N++;
  }
  
  public void insertAfter(Node n1, Node n2) {
    
    if(n1 == null || n2 == null)
      return;
    n2.next = n1.next;
    n1.next = n2;
    N++;
    
  }
  
  public static int max(Node first) {
    
    int max = 0;
    for(Node x = first; x != null; x = x.next) {
      int n = Integer.parseInt(x.item);
      if(n > max)
        max =n; 
    }
     
    return max;
    
  }
  
  public static int max(Node n, int m) {
    if(n == null)
      return m;
    if(n.next == null)
      return m;
    if(Integer.parseInt(n.item) > m)
      m = Integer.parseInt(n.item);
    n = n.next;
    return max(n, m);
    
    
    
  }
  
    
 

  public static void main(String[] args) {
    LinkedList list = new LinkedList();
    list.add("3");
    list.add("5");
    list.add("2");
    list.add("1");
    StdOut.print(max(list.first, 0));
//    list.add("a");
//    list.add("x");
//    list.add("b");
//    LinkedList e = new LinkedList();
//    e.add("e");
//    list.insertAfter(list.first, e.first );
//    for (Node x = list.first; x != null; x = x.next)
//      StdOut.println(x.item);
 

  }

}
