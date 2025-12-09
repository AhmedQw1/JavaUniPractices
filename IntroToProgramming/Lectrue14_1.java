

public class Lectrue14_1 {
    public static void main ( String args []){


        /*write a loop that is going to print 
                the numbers form 1 to 5
        */

        /*
         * int i = 1; // initial value
         * i <= 5; // condition
         * i++ // increment
         */
        for (int i = 1 ;  i  <=  5 ; i++ ){
            System.out.print(i + " " );
        }

        System.out.println(); // Create new Line

        for (int i = 1 ;  i  <=  5 ; i++  ){
            System.out.print(i + " " );
        }

        System.out.println(); // Create new Line

        for (int i = 1 ;  i  <=  5 ; i++  ){
            System.out.print(i + " " );
        }
                System.out.println(); // Create new Line


        for ( int i = 1 ; i <= 5 ; i++){ //out loop <---

            for (int j = 1 ;  j  <=  4 ; j++ ){ // inner loop <---
                System.out.print(j + " " );

            }
            System.out.println(); // Create new Line

        }
    }

}





