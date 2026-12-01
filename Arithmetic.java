
import java.util.Scanner;

//**Arithmetic Operations:** Accept two integers and display their:
    //- Addition
   // - Subtraction
    //- Multiplication
   // - Division
   //- Modulus


class Arithmetic
{
    public static void main(String args[])
    {
        Scanner input  = new Scanner(System.in);

        int a, b;

        System.out.print("Enter first number: ");
        a = input.nextInt();

        System.out.print("Enter second number: ");
        b = input.nextInt();

        System.out.println("Addition = " + (a + b));
        System.out.println("Subtraction = " + (a - b));
        System.out.println("Multiplication = " + (a * b));
            System.out.println("Division = " + (a / b));
            System.out.println("Modulus = " + (a % b));
    
    }
}


