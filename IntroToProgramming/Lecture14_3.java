

import java.util.Scanner;
public class Lecture14_3 {
        public static void main (String [] args){
    /* Ask the user to enter number of row, number of columns and symbol
    print the shape for the user:
    example:
    Enter rows: 3
    Enter columns: 4
    Enter Symbol: #
    # # # #
    # # # #
    # # # #
    */
        Scanner input = new Scanner (System.in);
        
        System.out.println("Enter number of rows: ");
        int rows = input.nextInt();
        
        System.out.println("Enter number of columns: ");
        int columns = input.nextInt();
        
        System.out.println("Enter a Symbol: ");
        char number = input.next().charAt(0);
        for ( int i = 1; i <= rows ; i++){
            for ( int j = 1; j <= columns ; j++  ){
                System.out.print(number + " ");

            }
            System.out.println();
        }
        
            
            
            
            
            
        }
    }