//19. **Comparison:** Accept two numbers and display the results of the following comparisons:
   // - First number greater than second
    //- First number less than second
   // - Both numbers equal
    //- Both numbers not equal
import java.util.Scanner;

class Comparison
{
    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);

        int a, b;

        System.out.print("Enter number: ");
        a = input.nextInt();

        System.out.print("Enter number: ");
        b = input.nextInt();

        System.out.println("Greater than = " + (a > b));
        System.out.println("Less than = " + (a < b));
        System.out.println("Equal to = " + (a == b));
        System.out.println("Not equal to = " + (a != b));
        System.out.println("Greater or equal = " + (a >= b));
        System.out.println("Less or equal = " + (a <= b));
    }
}
