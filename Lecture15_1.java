
public class Lecture15_1 {
    public static void main ( String [] args){
        //Create An Array
        //Type [] arrayName = new Type [Size];

                        //5  6  6  19 11
        // indexes means [0, 1, 2, 3, 4]
        int [] arr = new int [5];  // [5, 6, 11, 19, 11]
        double [] hhh = new double[5]; // [5, 6, 11, 19, 11]
        String [] names = new String [5]; // ["Ahmed", "6", "11", "19", "11"]
        // 0, 1, 2, 3
        names[0] = "Ahmed";
        arr[4] = 19;
        arr[0] = 5;
        arr[1] = 6;
        arr[2] = arr[0] + arr[1];
        //         5    +    6
        arr[3] = arr[1];

        System.out.println("The value of index 1 is "
        + arr[1] );
        System.out.println("The value of index 2 is "
        + arr[2] );
                System.out.println("The value of index 3 is "
        + arr[3] );


    }
}
