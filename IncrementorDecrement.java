
import java.util.Scanner;

//18. **Increment and Decrement:** Accept an integer and demonstrate the results of:
class IncrementorDecrement{
    public static void main(String[] args) {
        System.out.println("Enter a number");
        int a;
        Scanner input=new Scanner(System.in);
        a=input.nextInt();
        System.out.println("increment"+(++a));
        System.out.println("decrement"+(--a));
    }
}