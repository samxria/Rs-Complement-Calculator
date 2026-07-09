/*Program is meant to calculate r's complement by using subtraction of the complement 
r= base, binary = 2, octal = 8, decimal = 10, hexadecimal = 16
N = Number (number the user inputs)
n = number of digits in the number (190 has n = 3 digits)*/

//Group Members: Samaria Ellis, Martin Hare, Jacob Alexander
//Course: CS304-01 | Introduction to Computer Organization
//Due Date: April 22nd, 2026

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //allows user input
    Scanner keyboard = new Scanner (System.in);
        //allows files to connect
        CalculateComplement calc = new CalculateComplement();


    //introduces the user to the program and provides helpful tips for acurate 
    System.out.println("\n\n\nWelcome to our r's complement calculator.");
    System.out.println("\nThis calculator uses subtraction of r's complement to give find your answer." );
    System.out.println("\n\nHere are some tips to help: \n1. r = base\n\t- input '2' for binary\n\t- input '8' for octal\n\t- input '10' for decimal\n\t- input '16' for hexadecimal\n2. N = your number\n3. n= number of digits in your number\n");


    //ask user for the base of their number (r)
    System.out.println("\nWhat is the base (r) of your number?: ");
    int r = keyboard.nextInt();
    //ask user for their number (N)
    System.out.println("\nEnter your number (N): ");
     String Nvalue = keyboard.next();
    //ask user for how many digits their number has
    System.out.println("\nHow many digits does your number have (n) (note: begin counting at 1): ");
    int n = keyboard.nextInt();

    //validate
    if (n < Nvalue.length()){
        System.out.println("Invalid. n cannot be smaller than N");

    }else{
        String result = calc.findComplement(r,n,Nvalue);
        System.out.println("This is your formula:" + r + "^" + n + "-" + Nvalue);
        System.out.println(r + "'s Complement Result: " + result);
    }
    keyboard.close();
    }
    
}
