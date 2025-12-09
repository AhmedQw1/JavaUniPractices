/*Write a Java program that prompts the user to enter an initial wallet balance and the number of purchases they
want to make.
Inside a loop, prompt the user to enter the price of each item they want to buy. Before completing the purchase,
check if there is enough balance in the wallet. If the user has enough funds, deduct the amount and display the
remaining balance. If there are insufficient funds, print the message:
"Purchase cannot be completed. Insufficient funds."
At the end of the program, display the final wallet balance */



import java.util.Scanner;

public class LabAssessment5__202320192 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your wallet balance: ");
        double balance = input.nextDouble();

        System.out.print("Enter the number of purchases you want to make: ");
        int numPurchases = input.nextInt();

        for (int i = 1; i <= numPurchases; i++) {
            System.out.print("Enter price of item " + i + ": ");
            double price = input.nextDouble();

            if (price <= balance) {
                balance = balance - price;
                System.out.println("Purchase successful. Remaining balance: " + balance);
            } else {
                System.out.println("Purchase cannot be completed. Insufficient funds.");
            }
        }

        System.out.println("Final wallet balance: " + balance);
    }
}
