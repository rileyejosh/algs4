package edu.princeton.cs.algs4;
public class Exercise {
  
  /**
   * Checks whether the given string is operator
   * +, -, * or /
   * @param element
   * @return true or false
   */
  public static boolean isOperator(String element)
  {
      return element.equals("+") || element.equals("-") || 
             element.equals("*") || element.equals("/");
  }
  
  /**
   * Convert the given expression from infix to postfix
   * @param expression, string
   * @return postfix notation of expression
   */
  public static String infixToPostfix(String expression)
  {
      //create stacks to store operands and operators
      Stack<String> arguments = new Stack<String>();
      Stack<String> operators = new Stack<String>();
      
      //convert the expression from string to array
      String[] inputStream = expression.split(" ");
      for (int i = 0; i < inputStream.length; i++)
      {
          String element = inputStream[i];
          //store operator in operators stack
          if (isOperator(element))
          {
              operators.push(element);
          }
          //combine last two operands and last operator
          //to create the new operand
          else if (element.equals(")"))
          {
              String arg2 = arguments.pop();
              String arg1 = arguments.pop();
              String op = operators.pop();
              String newArgument = arg1 + arg2 + op;
              arguments.push(newArgument);
          }
          //ignore left parentheses
          else if (element.equals("("))
          {
              continue;
          }
          //store argument in arguments stack
          else
          {
              arguments.push(element);
          }
      }
      
      return arguments.pop();
  }

  public static void main(String[] args)
  {
      //take input from user, from standard input
      String expression = StdIn.readLine();
              
      String postfix = infixToPostfix(expression);
      
      //print the result
      StdOut.printf("Infix expression:\n%s\n\n", expression);
      StdOut.printf("Postfix expression:\n%s\n", postfix);            
  }
}