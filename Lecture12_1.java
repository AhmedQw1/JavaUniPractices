public class Lecture12_1 {
    public static void main(String[] args) {
        /*
         * int i = 1; // initial value
         * while (i <= 10)
         * i++;
         */



        // Program1: print out the word "Java" 10 times.

            int i = 1; // initial value
            while (i <= 10) {
                System.out.println("Java");
                i++; // increment
            }

        System.out.println(); // new line

        // Program2: print numbers from 1 to 5. and the sum of 1-5
            int o = 0;
            int j = 1;
            while (j <= 5) {
                System.out.println(j);
                o = o + j;
                j++;
            } System.out.println("the sum is " + o);

        System.out.println();

        // Program3: print numbers from 10 down to 1.
            int k = 10;
            while (k >= 1) {
                System.out.println(k);
                k--;
            }

        System.out.println();

        // Program4: find the summation of numbers between 1 and 5.

            int sum = 0; // to store the result
            int m = 1;
            while (m <= 5) {
                System.out.println(m);
                sum = sum + m; // sum = sum + m
                m++;
            }
            System.out.println("The sum is " + sum);

        System.out.println();

            /*
             * 1 <= 3
             * 2 <= 3
             * 3 <= 3
             * 4 <= 3  false
             */
        // Program5: find the multiplication of numbers 1 to 3.
            int n = 1;
            int l = 1;
            while (n <= 3) {
                n++;
                l = l * n;


            }

            System.out.println("The result "+ l );

        System.out.println();

        /*
         Practice:
         Write a program that asks the user to enter the
         initial value and the final value,
         then print the result of the summation
         between the entered values.
         */
    }
}

