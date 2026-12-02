/*
Final Project
Library Management System: Payment
Dumlao, Jeremiah Briel R.

Problem:
Make a program that allows the user to pay for their chosen book in a library.

Input:
Payment
numberOfDays

Process:
Compute for change after user inputs payment
============================================
Overnight: P50
Multi-day: P100 * numberOfDays
Monthly: P1000
============================================
Determine if the user payed the required amount

Output:
Display whether the payment succeeded or failed
Display additional payment details
 */

import java.util.Scanner;
import java.lang.*;
import java.util.*;

public class Payment{
    public static void Payment() {
        Scanner keyboard = new Scanner(System.in);

        //initialization of variables
        int payment;
        int overnight = 50;
        int monthly = 1000;
        int numberOfDays;
        int multiDay;
        int change;
        String book = "";

        //allows the user
        System.out.print("Enter your payment: ");
        payment = keyboard.nextInt();

        //switch case chooses how long the user will borrow the book
        switch (payment) {
            case 1:
                change = payment - overnight;
                System.out.print("Payment successful! Your change is Php " + change);
                System.out.print("Borrowing confirmed.");
                System.out.print("Borrowed " + book + " for tonight.");
                if (payment < overnight) {
                    change = overnight - payment;
                    System.out.print("Payment failed! You are short of Php " + change);
                }
                break;
            case 2:
                System.out.print("Enter the number of days you will borrow this book: ");
                numberOfDays = keyboard.nextInt();
                multiDay = 100 * numberOfDays;
                change = payment - multiDay;
                System.out.print("Payment successful! Your change is Php " + change);
                System.out.print("Borrowing confirmed.");
                System.out.print("Borrowed " + book + " for " + numberOfDays + " days.");
                if (payment < multiDay) {
                    change = multiDay - payment;
                    System.out.print("Payment failed! You are short of Php " + change);
                }
                break;
            case 3:
                change = payment - monthly;
                System.out.print("Payment successful! Your change is Php " + change);
                System.out.print("Borrowing confirmed.");
                System.out.print("Borrowed " + book + " for this month.");
                if (payment < monthly) {
                    change = monthly - payment;
                    System.out.print("Payment failed! You are short of Php " + change);
                }
                break;
        } //end of switch case
    } //end of method
} //end of class
