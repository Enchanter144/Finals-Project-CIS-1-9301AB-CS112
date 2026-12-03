import java.util.*;

public class ReturnBook {

    // Entry point called from the main method (case 2)
    public static void run() {
        returnBook(new Scanner(System.in));
    }

    // Same thing, but reuses the Scanner the main method already opened
    public static void run(Scanner kbd) {
        returnBook(kbd);
    }

    public static void displayInstructions() {
        System.out.println("Enter the name of the book you are returning (full or partial):");
    }

    // Searches the inventory without fixed indexes, so books can be added/removed freely.
    // An exact title match wins; otherwise all partial matches are returned.
    public static List<Book> findMatches(String input) {
        List<Book> partialMatches = new ArrayList<>();
        for (Book book : Book.bookInventory) {
            if (book.title.equalsIgnoreCase(input)) {
                return new ArrayList<>(List.of(book));
            }
            if (book.title.toLowerCase().contains(input.toLowerCase())) {
                partialMatches.add(book);
            }
        }
        return partialMatches;
    }

    // If more than one book matches, let the user choose which one
    public static Book askUserToPick(List<Book> matches, Scanner kbd) {
        System.out.println("Multiple books match your search:");
        for (int i = 0; i < matches.size(); i++) {
            System.out.println((i + 1) + ". " + matches.get(i).title
                    + " (" + matches.get(i).category + ")");
        }
        System.out.println("Enter the number of the book you are returning (0 to cancel):");
        try {
            int choice = Integer.parseInt(kbd.nextLine().trim());
            if (choice == 0) {
                System.out.println("Return cancelled.");
                return null;
            }
            if (choice < 1 || choice > matches.size()) {
                System.out.println("Invalid selection.");
                return null;
            }
            return matches.get(choice - 1);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return null;
        }
    }

    public static void returnBook(Scanner kbd) {
        // 1. Which book?
        displayInstructions();
        String input = kbd.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("No book name entered.");
            return;
        }

        List<Book> matches = findMatches(input);
        if (matches.isEmpty()) {
            System.out.println("Sorry, no book in the library matches \"" + input + "\".");
            return;
        }

        Book book = (matches.size() == 1) ? matches.get(0) : askUserToPick(matches, kbd);
        if (book == null) {
            return;
        }

        // 2. Who borrowed it? (the borrow record is stored by title + borrower name)
        String name = "";
        while (name.isEmpty()) {
            System.out.print("Enter Borrower Name: ");
            name = kbd.nextLine().trim();
            if (name.isEmpty()) System.out.println("Name cannot be empty.");
        }

        // 3. BorrowBook removes the record AND adds the copy back to amountAvailable
        if (BorrowBook.returnCopy(book, name)) {
            System.out.println("Return Confirmed");
            System.out.println("Book '" + book.title + "' has been returned by " + name + ".");
            System.out.println("Copies now available: " + book.amountAvailable);
        } else {
            System.out.println("No borrow record found for \"" + book.title + "\" under the name \"" + name + "\".");
        }
    }
}
