import java.util.*;

public class parctice {
    public static void main(String[] args) {
        System.out.print("please enter a code: ");
        Scanner input = new Scanner(System.in);
        int code = input.nextInt();
        
        switch(code) {
            case 1: 
                System.out.print("Java and ");
            case 2: 
                System.out.println("Python"); 
                break;
            case 3: 
                System.out.print("C and ");
            default: 
                System.out.println("C++");
        } // end switch block
    } // end main block
} // end class block
