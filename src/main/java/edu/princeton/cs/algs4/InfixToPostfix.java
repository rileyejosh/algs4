package edu.princeton.cs.algs4;

// ex: ab+
public class InfixToPostfix {

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    String input = StdIn.readLine();
    String[] expr = input.split(" ");
    int N = expr.length;
    String operators = "+-*/";
    Stack<String> operand = new Stack<>();
    Stack<String> operator = new Stack<>();
    for (int i = 0; i < N; i++) {

      String e = expr[i];

      if (operators.contains(e))
        operator.push(e);
      else if (!operators.contains(e) && !e.equals(")") && !e.equals("(")) {
        operand.push(e);

      } else if(e.equals("(")) continue;
      else if (e.equals(")")) {
        String op2 = operand.pop();
        String op1 = operand.pop();
        String op = operator.pop();
        String arg = op1 + op2 + op;
        operand.push(arg);
        
       // StdOut.print(arg);


      }
    }
    StdOut.print(operand.pop());
  }

}
