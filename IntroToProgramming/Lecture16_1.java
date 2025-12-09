import java.util.Scanner;

public class Lecture16_1 {
    public static void main (String [] args ){

        Scanner input = new Scanner (System.in);

        //1-Enter the size of the array
        System.out.println("Enter the array size: ");
        int size = input.nextInt();

        //2-Create The array
        int [] myArray = new int [size];


        //3- Assign Array Elements
        for (int i = 0 ; i < myArray.length ; i++){
            System.out.println("Enter the value of index "
                    + i);
            myArray[i] = input.nextInt();
        }

        //4-Find the maximum Number
        int sumOfallnumbers = 0;
        int max = myArray[0]; // Assume that the first number is the maximum
        for (int i = 0 ; i < myArray.length ; i++){
            if (myArray[i] > max)
                max = myArray[i];
            sumOfallnumbers = sumOfallnumbers + myArray[i];
        }
        System.out.println("The Maximum Number is " + max);
        System.out.println("The Sum of all numbers is " + sumOfallnumbers);

        //5-Find the minmum Number
        int min = myArray[0]; // Assume that the first number is the maximum
        for (int i = 0 ; i < myArray.length ; i++){
            if (myArray[i] < min)
                min = myArray[i];
        }
        System.out.println("The Minmum Number is " + min);

        //6- priint even numbers
        int sumEven = 0;
        for (int i = 0 ; i < myArray.length ; i++){
            if (myArray[i] %2 ==0){
            System.out.println(myArray[i] + " is Even");
            sumEven = sumEven + myArray[i];

            }
            else {
                System.out.println(myArray[i] + " is Odd");
            }

        }  System.out.println("The sum of even numbers is " + sumEven);




    }

}
