
//23. **Shopping Bill**

  //  Ask the user to enter:
  //  - Product name
   // - Quantity
  //  - Price per item

   // Calculate the total price, discount (10%), and final amount.


import java.util.Scanner;

public class ShoppingBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        int quantity;
        double price, total, discount, finalAmount;

        System.out.print("Enter product name: ");
        name = sc.nextLine();

        System.out.print("Enter quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter price: ");
        price = sc.nextDouble();

        total = quantity * price;
        discount = total * 10 / 100;
        finalAmount = total - discount;

        System.out.println("Product Name: " + name);
        System.out.println("Total Price: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);

    
    }
}
