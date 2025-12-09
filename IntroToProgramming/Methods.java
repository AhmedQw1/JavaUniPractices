import java.util.Scanner;
public class Methods{
    public static void main(String[] args){
        // Math examples
        int a = 10;
        int b = 25;

        int num = Math.max(a, b);
        System.out.println("The maximum number is: " + num);

        int myMin = Math.min(a, b);
        System.out.println("The minimum number is: " + myMin);

        double power = Math.pow(10, 3);
        System.out.println("10 to the power of 3 is: " + power);

        double sumResult = returnSum(15, 10, 5.5);
        System.out.println("The sum is: " + sumResult);
        
        // Average calculation
        Scanner input = new Scanner(System.in);
        System.out.println("Enter First number: ");
        int num1 = input.nextInt();
        System.out.println("Enter Second number: ");
        int num2 = input.nextInt();
        System.out.println("Enter Third number: ");
        double num3 = input.nextInt();
        //Call Average Method
        double average = returnInputAverage(num1, num2, (int) num3);
        System.out.println("The Average is: " + average);
        
    }
    
    public static double returnSum(int a, int b, double c)
    {
        double result = a + b + c;
        return result;
    }
    public static double returnInputAverage(int num1, int num2, int num3){
        double averageResult = (num1 + num2 + num3) / 3;
        return averageResult;
    }

}