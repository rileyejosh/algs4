package edu.princeton.cs.algs4;

import java.io.File;

public class ListingFiles {

  public static void list(Queue<String> q, File file, int depth) {
    
    File[] files = file.listFiles();
    int i = 0;
    String in = "";
    for(i = 0; i < depth; i++)
      in += "  ";
    
    for(File f : files) {
      q.enqueue(in + f.getName());
      if(f.isDirectory()) {
       depth++;
       list(q, f, depth);
      }
      
      
      
    }
        
    
    
  }
  public static void main(String[] args) {
    
      String file = args[0];
      StdOut.println(file);
      File fileName = new File(file);
      Queue<String> q = new Queue<>();
      ListingFiles.list(q, fileName, 1);

      for(String s : q)
        StdOut.println(s);
      
      
  }

}
