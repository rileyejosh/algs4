package edu.princeton.cs.algs4;

public class Excercise1_3_9 {



  public static void main(String[] args) {
    String input = StdIn.readLine(); 
    String[] expression = input.split(" ");
    int N = expression.length;
    Stack<String> operator = new Stack<>();
    Stack<String> operand = new Stack<>();
    String operators = "+-*/";
    for (int i = 0; i < N; i++) {

      String e = expression[i];
      if (!operators.contains(e) && !e.equals(")"))
        operand.push(e);
      else if (operators.contains(e))
        operator.push(e);
      else if (e.equals(")")) {
        String op2 = operand.pop();
        String op1 = operand.pop();
        String newExpr = "(" + op1 + operator.pop() + op2 + ")";
        operand.push(newExpr);
        

      }


    }
    StdOut.println(operand.pop());

  }
}
