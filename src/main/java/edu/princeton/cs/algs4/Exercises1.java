package edu.princeton.cs.algs4;

public class Exercises1 {
  public static int mystery(int a, int b) {

    if (b == 0)
      return 1;
    if (b % 2 == 0)
      return mystery(a * a, b / 2);
    return mystery(a * a, b / 2) * a;
  }

  public static double ln(double N) {

    // base case
    if (N == 1)
      return 0;
    // recursive call
    return Math.log(N) + ln(N - 1);

  }


  public static void main(String[] args) {
    int i = 0;
    String[] lines = new String[100];
    while (!StdIn.isEmpty()) {
      String commands = StdIn.readLine();
      lines[i] = commands;
      
      i++;
    }
    int size = i;
    
    for(i = 0; i < size; i++) {
      String[] line = lines[i].split(" ");
      String name = line[0];
      int num1 = Integer.parseInt(lines[1]);
      int num2 = Integer.parseInt(lines[2]);
      StdOut.printf("%s\t%d\t%d\t%.3f", name, num1, num2, (double)(num1/num2));
      
    }
    
  }

}
