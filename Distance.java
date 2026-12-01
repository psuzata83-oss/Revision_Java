//13. **Distance Converter:** Accept distance in kilometers and convert it into meters and centimeters.

import java.util.Scanner;

class Distance {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double kilometer, meter, centimeter;

        System.out.print("Enter kilometer: ");
        kilometer = input.nextDouble();

        meter= kilometer * 1000;
        centimeter = kilometer * 100000;

        System.out.println("Meter = " + meter);
        System.out.println("Centimeter = " + centimeter);
    }
}