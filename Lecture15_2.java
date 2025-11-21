/* The program want us to ask the user to enter the size of array,
 * then create an array of that size,
 * then ask the user to enter values to assign them to each index of the array,
 * then find the sum and find the average of all elements in the array.*/

import java.util.Scanner;

public class Lecture15_2 {
    public static void main ( String [] args){
        Scanner input = new Scanner (System.in);

       System.out.println("Enter the array Size: ");
       int size = input.nextInt();
        //[0, 1, 2, 3, 4] // size according to the input of the user
        //[6, 11, 19, 5, 3] // the values according the input of the user



       //Create Array
       int [] numbers = new int [size]; //5

       //Assign Values in Array
       for (int i = 0; i <  numbers.length; i++){
           System.out.println("Enter the value of index " + i);
           numbers[i]= input.nextInt();

       }
       //Print array elements
       for (int i = 0; i < numbers.length; i++){
            System.out.println(numbers[i]);
       }

        //ALWAYS If the question asked to find max/ sum / min / avr-> create a variablen to store the result.

        //Find the sum of all elements in array
        int sum = 0;
        for (int i = 0; i <numbers.length ; i++){
            sum = sum + numbers[i]; // sum = sum + numbers[i]; 
        }
        System.out.println("The Sum of all elements is " + sum);

        //Find the average of all elements in array
        double  avr = sum / size; 
             //    = sum / numbers.length;

        System.out.println("The Average of all elements is " + avr);
    }
}
