import java.util.Scanner;

/**
 * Write a description of class PostFixCalculator here.
 *
 * @author Alex harriman
 * @version 12/7/2026
 */
public class PostFixCalculator
{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String expression = "";
        while(!expression.equalsIgnoreCase("done")){
            System.out.print("Enter a postfix expression or DONE to end: ");
            expression = input.nextLine();
            if (!expression.equalsIgnoreCase("done")){
                Stack<Double> numbers = new Stack<Double>();
                String[] parts = expression.split(" ");
                for (int i = 0; i < parts.length; i++){
                    String part = parts[i];
                    if(!part.equals("+") && !part.equals("-") && !part.equals("*") && !part.equals("/")){
                        numbers.push(Double.parseDouble(part));
                    }

                    else{
                        double right = numbers.pop();
                        double left = numbers.pop();
                        double answer = 0;

                        if(part.equals("+")){
                            answer = left + right;
                        }
                        else if(part.equals("-")){
                            answer = left - right;
                        }
                        else if(part.equals("*")){
                            answer = left * right;
                        }
                        else if(part.equals("/")){
                            answer = left / right;
                        }
                        numbers.push(answer);
                    }
                }
                double result = numbers.pop();
                    System.out.println("The Expression" + expression + " evaluates to " + result + ".");
                    System.out.println("Press Enter to continue");
                    input.nextLine();
            }
        }
    }
}