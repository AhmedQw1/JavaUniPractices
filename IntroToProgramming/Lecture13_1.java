
import java.util.*;
public class Lecture13_1 {
        public static void main (String [] args){
        /* Write a program to ask the user to enter numbers,
        if he entered 0 stop the program, 
        otherwise print the sum of all entered numbers. 
        */ 
           
            
            /**DO WHILE LOOP**/
            Scanner input = new Scanner (System.in);
            int sum = 0;
            int num;
            do {
                System.out.println("Enter a number, (0 to exit):");
                num = input.nextInt();
                sum = sum + num;
            } while (num != 0 );
            
            System.out.println("The sum is " + sum);
            
            
            /*Practice:
                Take String inputs, if he ented q exit(quit)
            */
        }
        
    
}
