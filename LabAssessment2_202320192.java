import java.util.Scanner;

public class LabAssessment2_202320192 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter day type (1 = Weekday, 2 = Weekend): ");
        int dayType = input.nextInt();

        System.out.print("Enter time slot (1 = Breakfast, 2 = Lunch, 3 = Dinner): ");
        int timeSlot = input.nextInt();

        String meal;

        if (dayType == 1) {  // Weekday
            switch (timeSlot) {
                case 1:
                    meal = "Sandwich";
                    break;
                case 2:
                    meal = "Fried Rice";
                    break;
                case 3:
                    meal = "Shawarma";
                    break;
                default:
                    meal = "Invalid time slot";
            }
        } else if (dayType == 2) {  // Weekend
            switch (timeSlot) {
                case 1:
                    meal = "Crepe";
                    break;
                case 2:
                    meal = "Mandi";
                    break;
                case 3:
                    meal = "Pizza";
                    break;
                default:
                    meal = "Invalid time slot";
            }
        } else {
            meal = "Invalid day type";
        }

        System.out.println("Suggested meal: " + meal);
    }
}
