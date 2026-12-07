import java.util.Scanner;

/**
 * Write a description of class ConvertToBinary here.
 *
 * @author Alex Harriman
 * @version 12/7/2026
 */
public class ConvertToBinary
{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    String userInput = "";
    
    while (!userInput.equalsIgnoreCase("done")){
        System.out.print("Enter an Integer in [0, " + Integer.MAX_VALUE + "] or done to end: ");
        userInput = input.nextLine();
        if(!userInput.equalsIgnoreCase("done")){
            int number = Integer.parseInt(userInput);
            Stack<Integer> remainder = new Stack<Integer>();
            if (number == 0){
                remainder.push(0);
            }
            while (number > 0){
                int digits = number % 2;
                remainder.push(digits);
                number = number / 2;
            }
            System.out.print("The equivalent binary number is: ");
            while(!remainder.isEmpty()){
                System.out.print(remainder.pop());
            }
            System.out.println();
            System.out.println("Press Enter to continue");
            input.nextLine();
        }
    }
    input.close();
}
}