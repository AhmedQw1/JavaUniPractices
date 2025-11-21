import java.util.*;

public class DoWhileLoopForString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String str;
        
        do {
            System.out.print("Enter a String (q to quit): ");
            str = input.next(); 
            System.out.println("You typed: " + str);

        } while (!str.equals("q") && !str.equals("Q"));

        System.out.println("Program ended");
    }
}
