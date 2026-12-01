import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class SearchBook {
    public static void run() {

        displayInstructions();

        Scanner kbd = new Scanner(System.in);

        //initialize variable input as String
        String input = kbd.nextLine().trim();

        //catch if user input is empty
        if (input.isEmpty()) {
            System.out.println("No book name entered.");
            return;
        }

        //both of these use the same method logic, just diff names,
        // these are technically not necessary since we can just keep calling the methods, but it's not good for the cpu
        //stores the results of the method (which is to find any/all matching book title to what the user inputted)
        List<Book> matches = findMatches(input);
        List<Integer> borrowedIndexNumber = findBorrowMatches(input);

        // Check whether both searches returns nothing
        if (matches.isEmpty() && borrowedIndexNumber.isEmpty()) {
            System.out.println("No matching books found.");
            return;
        }
        System.out.println("\nThese are the matching books:");

        //prints all books that might match with what the user inputted
        for (int i = 0; i < matches.size(); i++) {
            Book book = matches.get(i);
            System.out.print((i + 1) + ". " + book.title + " / ");
            System.out.print("Category: " + book.category + " / ");
            System.out.print("Available: " + book.amountAvailable + " / ");
            System.out.println("");
        }

        //prints the borrowing record of the books that got printed
        //prints nothing if there are no borrowing record for the book
        System.out.print("");
        System.out.print("Showing the borrowing record of all related books");
        for (int i = 0; i < borrowedIndexNumber.size(); i++) {
            int index = borrowedIndexNumber.get(i);
            System.out.println("");
            System.out.print("Record #" + (i + 1) + " / ");
            System.out.print("Book: " + BorrowBook.recordTitles[index] + " / ");
            System.out.print("Borrower: " + BorrowBook.recordNames[index]);
        }
        System.out.println("");
        System.out.println("");
    }

    public static void displayInstructions(){
        System.out.println("Enter book name (full or partial):");
    }

    //reused the code from Return Book class, the one that finds possible book matches to what the user inputs
    public static List<Book> findMatches(String input) {
        return ReturnBook.findMatches(input);
    }

    //same method, but modified to keep/list the index number of the array in BorrowBook class
    public static List<Integer> findBorrowMatches(String input) {
        //list initialization
        List<Integer> exactMatches = new ArrayList<>();
        List<Integer> partialMatches = new ArrayList<>();
        for (int i = 0; i < BorrowBook.recordCount; i++) {
            //stores the book title of the current iteration
            String title = BorrowBook.recordTitles[i];
            //compares title(name/String of this book's iteration) and input(what the user put in)
            if (title.equalsIgnoreCase(input)) {
                //if they are the same, stores the current [i] inside exactMatches
                //[i] because index number is the one needed instead of the title, so it can be referenced/matched later when identifying who borrowed what book
                exactMatches.add(i);
            }
            //converts both title and input to lowercase for better matching
            //it then checks if title contains what the user inputted
            //ex: title "the stranger" contains "the" which is what the user inputted
            else if (title.toLowerCase().contains(input.toLowerCase())) {
                partialMatches.add(i);
            }
            //all that repeats for every book inside the array
        }
        //returns only one book if we find an exact match
        //so it doesn't display all the other partial matches
        if (!exactMatches.isEmpty()) {
            return exactMatches;
        }
        //returns all the indexes of partial matching books
        return partialMatches;
    }
}