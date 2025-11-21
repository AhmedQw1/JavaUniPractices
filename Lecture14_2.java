

import java.util.Scanner;
public class Lecture14_2 {
    
    public static void main (String [] args ){
        Scanner input = new Scanner (System.in);
        
        System.out.println("Enter a Number: ");
        int num = input.nextInt();
            
        
        for (int i = 1; i <= num; i++){ // Outer Loop - Number of Lines
            for (int j = 1 ; j <= i; j++){ // Inner Loop - What to print in each line
                System.out.print(j + " ");
            }
            System.out.println();
            
            /* 
            if num = 3
            1
            1 2
            1 2 3
            */
        }
             
        for (int u = 1 ; u <= num; u++){ // Outer Loop - Number of Lines
            for (int j = 1 ; j <= u; j++){ // Inner Loop - What to print in each line
                System.out.print(u + " ");
            }
            System.out.println();
            
            /*
            if num = 3
            1
            2 2
            3 3 3
            */
        }
                
        
        
        
        
    }
    
}
