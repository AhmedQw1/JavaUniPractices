/*
 * 9. Write a Java program that asks the user to enter a number N and then
 *  prints the sum of all odd 1, 3, 5, 7....
    numbers from 1 to to the last input number by the user.
    Hint: Use a for loop and an if statement to check for odd numbers.
 */

import java.util.Scanner;
public class Quiz2Practice {
    public static void main(String[] args){
        Scanner input  = new Scanner(System.in);

        System.out.println("Enter A number: ");
        int inputNumber = input.nextInt();


        int  sum = 0;
        for(int i = 1; i <= inputNumber; i++){
            if( i % 2 !=0){
                sum = sum + i;
                System.out.println("Odd number: " + i);
            }

        }

        System.out.println("Sum of odd numbers: " + sum);

    }
}
