
import java.util.Scanner;

//8. **Personal Information:** Ask the user to enter their name, age, address, and phone number. Display the entered information.
class Personalinformation{
    public static void main(String[] args) {
        String name;
        double age;
        String address;
        int phonenumber;
        Scanner input=new Scanner(System.in);
        System.out.println("name ");
        name= input.next();
        System.out.println("age");
        age=input.nextDouble();
        System.out.println("address");
        address=input.next();
        System.out.println("phonenumber");
        phonenumber=input.nextInt();
        System.out.println(name);
        System.out.println(age);
        System.out.println(address);
        System.out.println(phonenumber);
}
}