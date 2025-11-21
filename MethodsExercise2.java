/*Methods Exercise

Write a Java program that takes user input for basic salary, allowances, and deductions, calculates the net salary, and displays a salary slip.
This class should have three methods:
1.	calculateNetSalary method
o	Receives basic salary, allowances, and deductions as double values.
o	Returns the net salary using the formula:
o	Net Salary = Basic + Allowances - Deductions
2.	printSalarySlip method
o	Receives basic salary, allowances, deductions, and net salary.
o	Prints a formatted salary slip, including:
	Basic Salary
	Allowances
	Deductions
Net Salary
The main method
Prompts the user to enter basic salary, allowances, and deductions.
Calls calculateNetSalary() to get the net salary.
Calls printSalarySlip() to display the salary slip.
 */


public class MethodsExercise2 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basicSalary = scanner.nextDouble();

        System.out.print("Enter Allowances: ");
        double allowances = scanner.nextDouble();

        System.out.print("Enter Deductions: ");
        double deductions = scanner.nextDouble();

        double netSalary = calculateNetSalary(basicSalary, allowances, deductions);
        printSalarySlip(basicSalary, allowances, deductions, netSalary);
    }

    public static double calculateNetSalary(double basic, double allowances, double deductions) {
        return basic + allowances - deductions;
    }

    public static void printSalarySlip(double basic, double allowances, double deductions, double netSalary) {
        System.out.println("Basic Salary:  " + basic);
        System.out.println("Allowances: " + allowances);
        System.out.println("Deductions: " + deductions);
        System.out.println("Net Salary: " + netSalary);
    }
}
