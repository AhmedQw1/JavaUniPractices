import java.util.*;

public class DoWhileLoopForChar {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        char ch;

        do {
            System.out.println("Enter a Character (Q/q to Quit): ");
            ch = input.next().charAt(0);  // take the first character of the input

            System.out.println("You typed: " + ch);

        } while (ch != 'q' && ch != 'Q'); // stop only if q or Q is entered

        System.out.println("Program ended!");
    }
}
