package edu.princeton.cs.algs4;

public class EvaluatePostfix {

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    String input = StdIn.readLine();
    String[] expr = input.split("");

    Stack<Integer> operand = new Stack<>();
    int N = expr.length;
    String operators = "+-*/";
    for(int i = 0; i < N; i++) {
      String e = expr[i];
      if(!operators.contains(e))
        operand.push(Integer.parseInt(e));
      else {
        
        Integer op2 = operand.pop();
        Integer op1 = operand.pop();
        if(e.equals("+"))
          operand.push(op1 + op2);
        else if(e.equals("-"))
          operand.push(op1 - op2);
        else if(e.equals("*"))
          operand.push(op1 * op2);
        else if(e.equals("/"))
          operand.push(op1 / op2);
        
      }
        
    }
    StdOut.println(operand.pop());
  }

}
