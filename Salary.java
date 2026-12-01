
import java.util.Scanner;

//12. **Salary Calculator:** Accept basic salary, house rent allowance (HRA), and dearness allowance (DA). Calculate gross salary.

class Salary{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a basic salary");
        Double basic=input.nextDouble();
        System.out.println("Enter a HRA");
        Double HRA=input.nextDouble();
        System.out.println("Enter a DA");
        Double DA=input.nextDouble();
        double gross=basic+HRA+DA;
        System.out.println("gross salary: "+gross);
    }
}