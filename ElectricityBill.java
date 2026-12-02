
import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter electricity units consumed: ");
        int units = input.nextInt();

        double bill;

        if (units <= 20) {
            bill = units * 5;
        } 
        else if (units <= 50) {
            bill = (20 * 5) + (units - 20) * 7;
        } 
        else {
            bill = (20 * 5) + (30 * 7) + (units - 50) * 10;
        }

        System.out.println("Total Electricity Bill = Rs. " + bill);

        input.close();
    }
}
