//25. **Bank Account Calculator**

  //  Accept the initial bank balance, deposited amount, and withdrawn amount. Calculate and display the final balance. 
  import java.util.Scanner;

public class BankAccount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance, deposit, withdraw, finalBalance;

        System.out.print("Enter initial bank balance: ");
        balance = sc.nextDouble();

        System.out.print("Enter deposited amount: ");
        deposit = sc.nextDouble();

        System.out.print("Enter withdrawn amount: ");
        withdraw = sc.nextDouble();

        finalBalance = balance + deposit - withdraw;

        System.out.println("Final Bank Balance = Rs. " + finalBalance);

    
    }
}