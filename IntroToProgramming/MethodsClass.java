import java.util.*;

public class MethodsClass {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter ur name ");
        String name = scanner.nextLine();

        System.out.println("Enter ur age");
        int age = scanner.nextInt();

        //Call or invoke the methods
        displayMessage(name, age);
        //Or invoke
        //displayMessage("Alice", 30);
    }
    public static void displayMessage(String n, int m){
        System.out.println("Hello " + n + ", you are " + m + " years old.");
    }

}
