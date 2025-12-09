
import java.util.Scanner;
public class Lecture17_2 {

    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        
        System.out.println("Enter the first Number: ");
        int n1 = input.nextInt(); //5
        
        System.out.println("Enter the Second Number: ");
        int n2 = input.nextInt(); //3
        
        System.out.println("Enter the Third Number: ");
        int n3 = input.nextInt(); //2
        
        //Call myAverage
        double result = myAverage (n1 , n2 , n3 );
        //     restult = 3.333;
        System.out.println("The result is " + result);
        
    }
    //                     myAverage (5          , 3 ,           2);
    public static double myAverage (int num1 , int num2 , int num3){
        double result = (num1+num2+num3)/3;  //=> result = 3.333;
        return result;  //return 3.333
    }
    
}
