
public class Lecture17_1 {
    
    
        
    public static void main (String [] args){
        
        double myMax = Math.max(10, 5.5);
        //array 
         int[] scores = {85, 90, 95, 100};
         int[] topScores = new int[4];
         
        System.out.println("Mymax is " + myMax);
        
        int myMin  = Math.min(4, 2);
        System.out.println("myMin is " + myMin);
        
        int a = 2;
        int b = 3;
        double myPow = Math.pow(a, b);
        System.out.println("myPow is " + myPow);
        
        //Calling return Type Method
        //1- create a variable with the same method Type
        double mySum = Summation (10 , 5 , 5.5 );
        System.out.println("mySum is " + mySum);

    }
    
    
    
/*Write a method that takes || accepts || recieves  two intergers and one double,
    then RETURN the summation of the three numbers */  
    
    
    /*public static (TYPE) (Name) (INPUTS){
        //Method Body
    }*/
    
    public static double Summation (int num1 , int num2 , double num3 ){
        //1- create a variable with the same method Type
        double result = num1+num2+num3;
        
       
        return result;
    }
    
}
