
import java.util.Scanner;


//14. **Age Calculator:** Accept the user's birth year and current year. Calculate their approximate age.
class Age{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("the user birth year");
        double age=input.nextDouble();
        System.out.println("the user current year");
        double age1=input.nextDouble();
        System.out.println("age"+(age-age1));

         }
}