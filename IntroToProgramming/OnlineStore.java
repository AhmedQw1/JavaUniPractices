import java.util.Scanner;

public class OnlineStore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Variables to store total store revenue
        double totalmoney = 0;

        // Variables to track status
        int appleqty = 0, applecount = 0;
        int milkqty = 0, milkcount = 0;
        int breadqty = 0, breadcount = 0;
        int eggsqty = 0, eggscount = 0;
        int chickenqty = 0, chickencount = 0;

        //Input the Number of Customers
        int n;
        do {
            System.out.print("Enter the total number of customers: ");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Number of customers must be positive. Please re-enter.");
            }
        } while (n <= 0);

        //Loop For Each Customer
        for (int i = 1; i <= n; i++) {
            System.out.println("\n----- Customer " + i + " -----");
            //this variable hold the sum before tax for the current customer
            double sum = 0;

            int items;
            do {
                System.out.print("Enter number of distinct items 1-5: ");
                items = sc.nextInt();
                if (items < 1 || items > 5) {
                    System.out.println("Invalid number of items must be between 1 to 5.");
                }
            } while (items < 1 || items > 5);

            //Loop For Each Item
            for (int j = 1; j <= items; j++) {
                System.out.println("Item " + j + " selection:");
                System.out.println("1. Apple   for $0.50");
                System.out.println("2. Milk    for $2.00");
                System.out.println("3. Bread   for $3.50");
                System.out.println("4. Eggs    for $4.00");
                System.out.println("5. Chicken for $8.00");

                int choice;
                do {
                    System.out.print("  Enter Product Choice 1-5: ");
                    choice = sc.nextInt();
                    if (choice < 1 || choice > 5) {
                        System.out.println("  Invalid Product ID. Please enter 1-5.");
                    }
                } while (choice < 1 || choice > 5);

                int quantity;
                do {
                    System.out.print("  Enter Quantity (1-50): ");
                    quantity = sc.nextInt();
                    if (quantity < 1 || quantity > 50) {
                        System.out.println("  Invalid Quantity. Please enter 1-50.");
                    }
                } while (quantity < 1 || quantity > 50);

                //Cart calculation and status updates
                double p = 0;
                switch (choice) {
                    case 1:
                        p = 0.50;
                        appleqty += quantity;
                        applecount++;
                        break;
                    case 2:
                        p = 2.00;
                        milkqty += quantity;
                        milkcount++;
                        break;
                    case 3:
                        p = 3.50;
                        breadqty += quantity;
                        breadcount++;
                        break;
                    case 4:
                        p = 4.00;
                        eggsqty += quantity;
                        eggscount++;
                        break;
                    case 5:
                        p = 8.00;
                        chickenqty += quantity;
                        chickencount++;
                        break;
                }

                double cost = p * quantity;
                sum += cost;
            }

            //Calculate tax and final Total
            double tax = sum * 0.05;
            double finaltotal = sum + tax;

            //Add to overall store revenue
            totalmoney += finaltotal;

            double finaltotalRounded = Math.round(finaltotal * 100) / 100.0;
            System.out.println("Total including tax: $" + finaltotalRounded);
        }

        //Store sales summary
        System.out.println("---------STORE SALES SUMMARY---------");

        System.out.println("Average quantity sold per product :");

        double appleAvg = 0;
        if (applecount > 0) {
            appleAvg = (double) appleqty / applecount;
        }
        System.out.println("Apple: " + appleAvg);

        double milkAvg = 0;
        if (milkcount > 0) {
            milkAvg = (double) milkqty / milkcount;
        }
        System.out.println("Milk: " + milkAvg);

        double breadAvg = 0;
        if (breadcount > 0) {
            breadAvg = (double) breadqty / breadcount;
        }
        System.out.println("Bread: " + breadAvg);

        double eggsAvg = 0;
        if (eggscount > 0) {
            eggsAvg = (double) eggsqty / eggscount;
        }
        System.out.println("Eggs: " + eggsAvg);

        double chickenAvg = 0;
        if (chickencount > 0) {
            chickenAvg = (double) chickenqty / chickencount;
        }
        System.out.println("Chicken: " + chickenAvg);

        System.out.println("Total Store Revenue (including taxes): $" + totalmoney);
    }
}