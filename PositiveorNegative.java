//17. **Positive, Negative, or Zero:** Accept a number and determine whether it is positive, negative, or zero using relational operators.
import java.util.Scanner;

class PositiveorNegative
{
    public static void main(String args[])
    {
        int n;
        Scanner input = new Scanner(System.in);
 System.out.print("Enter a number: ");
        n = input.nextInt();

        if(n > 0)
        {
            System.out.println("Positive Number");
        }
        else if(n < 0)
        {
            System.out.println("Negative Number");
        }
        else
        {
            System.out.println("Zero");
        }
    }
}