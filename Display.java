
import java.util.Scanner;



class Display{
    public static void main(String[] args) {
        String name;
        Double age;
        char s;
        Double price;
        
        Scanner input = new Scanner (System.in);
        System.out.println("Enter a name");
        name = input.nextLine();
        System.out.println("Enter a age");
        age=input.nextDouble();
        System.out.println("Enter a favorite");
        s=input.next().charAt(0);
        
        System.out.println("Enter the price of GTA-6");
        price=input.nextDouble(); 

        System.out.println(name);
        System.out.println(age);
        System.out.println(s);
        System.out.println(price);
    }
}
