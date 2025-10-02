package edu.princeton.cs.algs4;

public class QueueClient {

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    int k = Integer.parseInt(args[0]);
    Queue<String> q = new Queue<>();
    
    while(!StdIn.isEmpty()) {
      
      q.enqueue(StdIn.readLine());
    }

  }

}
