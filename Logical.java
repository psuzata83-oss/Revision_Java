//20. **Logical Operators:** Accept two integer values and check whether:
   // - Both numbers are positive.
    //- At least one number is positive.
    //- Both numbers are even.
    import java.util.Scanner;

class Logical
{
    public static void main(String args[])
    {
        Scanner input  = new Scanner(System.in);

        int a, b;

        System.out.print("Enter number: ");
        a = input.nextInt();

        System.out.print("Enter  number: ");
        b = input.nextInt();

        if(a > 0 && b > 0)
            System.out.println("Both numbers are positive");

        if(a > 0 || b > 0)
            System.out.println("At least one number is positive");

        if(a % 2 == 0 && b % 2 == 0)
            System.out.println("Both numbers are even");
    }
}