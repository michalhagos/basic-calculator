package com.pluralsight;


import java.util.Scanner;

public class CalculatorApp {

    public static void main(String[] args) {

        // create a scanner so we can take input from the user
        Scanner theScanner = new Scanner(System.in) ;
// below we will deal with the user interaction
// Ask first question here
        System.out.print("Enter the first number here: ");

// capture the answer and save in a variable
        double firstNumber = theScanner.nextDouble() ;
       // Ask 2nd  question here
        System.out.print("Enter the Second number here: ");

// capture the answer and save in a variable
        double secondNumber = theScanner.nextDouble() ;

        // eat the new line to be able to ask

        theScanner.nextLine();
        // one print line for the entire menu using the """
        System.out.print( """
             Possible calculations:
                (A) for Add
                (S) for Subtract
                (M) for Multiply
                (D) for Divide
             Please select an option:
       """

        );

String calculationChoice = theScanner.nextLine();

// calculate the result (multiply everytime for now)
      double result = firstNumber * secondNumber;
// display this to the user
        System.out.println("You chose " + calculationChoice + " so " + firstNumber + " * " + secondNumber + " = "  + result );

    }
}
