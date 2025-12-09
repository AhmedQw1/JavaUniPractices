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

public class Lecture18 {
    
    public static void main(String [] args){
        
        Scanner input = new Scanner (System.in);
        
        System.out.println("Enter Your Name: ");
        String name = input.nextLine();
        
        System.out.println("Enter Your Age: ");
        int age = input.nextInt();
        
        //call or Envoke void methods
        displayMsg (name , age);
        
      
    }
    
    
    public static void displayMsg (String n , int a){

        System.out.println("Happy Birthday " + n);
        System.out.println("Sweet " + a);
        
    }
    
}
