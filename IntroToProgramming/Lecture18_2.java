/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Teacher.VDI2
 */

import java.util.Scanner;
public class Lecture18_2 {
    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        
        System.out.println("Enter the Basic Salary:");
        double BasicSalary = input.nextDouble();
        
        System.out.println("Enter the allowance:");
        double allow = input.nextDouble();
        
        System.out.println("Enter the deduction:");
        double deduct = input.nextDouble();
        
        // Calling calculateNetSalary - Return Type Method
        double netSalary = calculateNetSalary (BasicSalary , allow , deduct);
       
        // Calling void method
        printSalarySlip (BasicSalary , allow , deduct, netSalary );
    }
    
    public static double calculateNetSalary (double BS, double A , double D) {
        double net = BS + A - D;
        
        return net; 
    }
    
    public static void printSalarySlip 
        (double BS , double A , double D, double N ){
        
            System.out.println("------Salary Slip------");
            System.out.println("Basic Salary " + BS);
            System.out.println("Allowance " + A);
            System.out.println("Deduction " + D);
            System.out.println("Net Salary " + N);
            System.out.println("--------------------");
      
    }
    
    
}
