
import java.util.Scanner;

//16. **Even or Odd:** Accept an integer and determine whether it is even or odd using the modulus operator.
class EvenorOdd{
    public static void main(String[] args) {
        int a,n;
        System.out.println("enter a number");
        Scanner input =new Scanner(System.in);
        a = input.nextInt();
        n = input.nextInt();
        if(n%a==0){
            System.out.println("even number");

        }else{
            System.out.println("odd number");
        }
    }
}
