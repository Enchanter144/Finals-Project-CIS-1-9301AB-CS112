/*
Library Management System: User Menu
Programmer: Junee R. Bae

Input: User selects one of the following: Borrow Book, Return Book, Check Available Book, Search Book.

Process:
1. display available functions
2. accept user's input
3. return the choice to main method
4. main method uses that inputted choice from user to select the proper program

Output: Display selected option and prompt for input.
*/

import java.util.*;
public class UserMenu {
public static int printSelection(Scanner kbd){
    while (true){
        System.out.println("Welcome to the City Library System");
        System.out.println("1. Borrow Book");
        System.out.println("2. Return Book");
        System.out.println("3. Check Available Books");
        System.out.println("4. Search Book");
        System.out.println("5. Exit");
        System.out.println("Enter your choice (1-5): ");

        int userChoice;

        try {
            userChoice = Integer.parseInt(kbd.nextLine().trim());

            //if choice is valid, return choice (which is the intended actions of the program)
            if (userChoice >= 1 && userChoice <= 5) {

                return userChoice;
                //use this as the deciding factor whether they are calling your class
                //IE; if user inputs "1" then they are calling "BorrowBook", if 2 they are calling "ReturnBook" and etc
                //This has already been implemented in the main method, go look at that instead
            }
        } catch (NumberFormatException e) {}//variable "e" eats/stores the crash (NumberFormatException)
    System.out.println("Invalid input. Please enter a number from 1 to 5.");
        //goes again and asks the user for another input because of the (while true loop)
    }
}
}


