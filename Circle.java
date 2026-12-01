
import java.util.Scanner;

//10. **Area of a Circle:** Ask the user to enter the radius and calculate the area of the circle.

class Circle{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a radius:");
        double r=input.nextDouble();
        double area=3.14*r*r;
        System.out.println("Area of circle= "+area);
    }
}