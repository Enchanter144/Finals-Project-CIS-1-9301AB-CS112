/*
 * Final Project
 * Library Management System: Check Available Books
 * Programmer: Sergiy Budeng
 *
 * Problem:
 * Make a program that allows the user to check all currently available books
 * within a specific category.
 *
 * Input:
 * Category number (integer)
 *
 * Process:
 * 1. Retrieve and display the list of unique book categories.
 * 2. Accept user input for their chosen category.
 * 3. Fetch all books belonging to the selected category.
 * 4. Iterate through the category's books and check if amountAvailable > 0.
 *
 * Output:
 * Display the numbered list of available books (skipping borrowed ones).
 */

import java.util.Scanner;

public class CheckAvailableBooks {

    public static void run() {
        Scanner kbd = new Scanner(System.in);

        // 1. Retrieve categories dynamically using the method from BorrowBook
        String[] categories = BorrowBook.getCategories();

        // 2. Display the categories to the user
        System.out.println("\nSelect Category");
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        // 3. Prompt for category selection
        System.out.print("Enter category number: ");
        int choice = 0;
        try {
            choice = Integer.parseInt(kbd.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
            return;
        }

        // Validate the user's choice
        if (choice < 1 || choice > categories.length) {
            System.out.println("Invalid category selection.");
            return;
        }

        String selectedCategory = categories[choice - 1];

        // 4. Retrieve books in the selected category and display the available ones
        System.out.println("Available " + selectedCategory + " Books:");
        Book[] booksInCategory = BorrowBook.getBooksInCategory(selectedCategory);

        boolean foundAvailable = false;

        // Loop through the books. We use (i + 1) to match the sample simulation's 
        // behavior where unavailable books are skipped in the visual list.
        for (int i = 0; i < booksInCategory.length; i++) {
            if (booksInCategory[i].amountAvailable > 0) {
                System.out.println((i + 1) + ". " + booksInCategory[i].title);
                foundAvailable = true;
            }
        }

        // Output message if all books in this category are currently borrowed
        if (!foundAvailable) {
            System.out.println("No books are currently available in this category.");
        }

        System.out.println(); // Print an extra line for visual spacing before returning to menu
    }
}