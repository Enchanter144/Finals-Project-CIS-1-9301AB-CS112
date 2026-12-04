/*
GUI
Dumlao, Jeremiah Briel R.
*/

import javax.swing.*;
import java.util.List;

public class GUI {
    public static void main(String[] args) {

        //This is a separate main method for a working GUI

        String[] options = {"Borrow Book", "Return Book", "Check Available Books", "Search Book", "Exit"};
        while (true) {
            int choice = JOptionPane.showOptionDialog(null, "City Library System", "Main Menu",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

            if (choice == JOptionPane.CLOSED_OPTION || choice == 4) break;

            switch (choice) {
                case 0: borrowBookGUI(); break;
                case 1: returnBookGUI(); break;
                case 2: checkAvailableGUI(); break;
                case 3: searchBookGUI(); break;
            }
        }
        System.exit(0);
    }

    // Lets the user pick one labelled item from a dropdown. Returns its index, or -1 if cancelled.
    static int pickIndex(String title, String message, String[] labels) {
        if (labels.length == 0) return -1;

        String pick = (String) JOptionPane.showInputDialog(null, message, title,
                JOptionPane.PLAIN_MESSAGE, null, labels, labels[0]);

        if (pick == null) return -1;

        for (int i = 0; i < labels.length; i++)
            if (labels[i].equals(pick)) return i;
        return -1;
    }

    // Keeps asking until the user enters a whole number in [min, max]. Returns min - 1 if cancelled.
    static int askInt(String message, int min, int max) {
        while (true) {
            String text = JOptionPane.showInputDialog(null, message);
            if (text == null) return min - 1;
            try {
                int value = Integer.parseInt(text.trim());
                if (value >= min && value <= max) return value;
                JOptionPane.showMessageDialog(null, "Enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Numbers only, please.");
            }
        }
    }

    // Keeps asking until the user enters non-empty text. Returns null if cancelled.
    static String askText(String message) {
        while (true) {
            String text = JOptionPane.showInputDialog(null, message);
            if (text == null) return null;
            text = text.trim();
            if (!text.isEmpty()) return text;
            JOptionPane.showMessageDialog(null, "This can't be empty.");
        }
    }

    //Borrow Book Section
    static void borrowBookGUI() {
        String[] categories = BorrowBook.getCategories();
        int catIndex = pickIndex("Borrow Book", "Choose a category:", categories);
        if (catIndex == -1) return;
        String category = categories[catIndex];

        Book[] books = BorrowBook.getBooksInCategory(category);
        String[] statuses = BorrowBook.getStatuses(books);
        String[] labels = new String[books.length];
        for (int i = 0; i < books.length; i++)
            labels[i] = books[i].title + " - " + statuses[i] + " (" + books[i].amountAvailable + ")";

        Book book = null;
        while (book == null) {
            int bookIndex = pickIndex("Borrow Book", category + " books:", labels);
            if (bookIndex == -1) return;
            if (BorrowBook.isAvailable(books[bookIndex])) book = books[bookIndex];
            else JOptionPane.showMessageDialog(null, "That book isn't available. Pick another.");
        }

        String[] accessLabels = new String[BorrowBook.ACCESS_NAMES.length];
        for (int i = 0; i < accessLabels.length; i++) {
            accessLabels[i] = BorrowBook.ACCESS_NAMES[i] + " (₱" + BorrowBook.ACCESS_RATES[i]
                    + (BorrowBook.ACCESS_PER_DAY[i] ? " per day)" : " flat rate)");
        }
        int accessIndex = pickIndex("Borrow Book", "Choose access type:", accessLabels);
        if (accessIndex == -1) return;
        int access = accessIndex + 1;

        int days = 1;
        if (BorrowBook.ACCESS_PER_DAY[accessIndex]) {
            days = askInt("Enter number of days:", 1, Integer.MAX_VALUE / BorrowBook.ACCESS_RATES[accessIndex]);
            if (days < 1) return;
        }

        String name = askText("Enter borrower name:");
        if (name == null) return;

        if (BorrowBook.processBorrow(book, name) == 0) {
            JOptionPane.showMessageDialog(null, "Unable to borrow this book.");
            return;
        }
        int cost = BorrowBook.calculateCost(access, days);

        int payment = askInt("Total cost: ₱" + cost + "\nEnter payment amount:", cost, Integer.MAX_VALUE);
        if (payment < cost) {
            JOptionPane.showMessageDialog(null,
                    "Payment cancelled, but the book is already marked as borrowed\n(same as the console version: borrowing is confirmed before payment is asked for).");
            return;
        }

        JOptionPane.showMessageDialog(null,
                "Payment successful! Change due: ₱" + (payment - cost) + "\n" +
                        "Book '" + book.title + "' is now borrowed by " + name + ".");
    }

    //Return Book Section
    static void returnBookGUI() {
        String input = askText("Enter the name of the book you are returning (full or partial):");
        if (input == null) return;

        List<Book> matches = ReturnBook.findMatches(input);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No book in the library matches \"" + input + "\".");
            return;
        }

        Book book;
        if (matches.size() == 1) {
            book = matches.get(0);
        } else {
            String[] labels = new String[matches.size()];
            for (int i = 0; i < matches.size(); i++)
                labels[i] = matches.get(i).title + " (" + matches.get(i).category + ")";
            int index = pickIndex("Return Book", "Multiple books match. Which one?", labels);
            if (index == -1) return;
            book = matches.get(index);
        }

        String name = askText("Enter borrower name:");
        if (name == null) return;

        if (BorrowBook.returnCopy(book, name)) {
            JOptionPane.showMessageDialog(null, "Book '" + book.title + "' returned by " + name +
                    ".\nCopies now available: " + book.amountAvailable);
        } else {
            JOptionPane.showMessageDialog(null, "No borrow record found for \"" + book.title +
                    "\" under the name \"" + name + "\".");
        }
    }

    //Check Available Books Section
    static void checkAvailableGUI() {
        String[] categories = BorrowBook.getCategories();
        int catIndex = pickIndex("Check Available Books", "Choose a category:", categories);
        if (catIndex == -1) return;
        String category = categories[catIndex];

        Book[] books = BorrowBook.getBooksInCategory(category);
        StringBuilder sb = new StringBuilder("Available " + category + " Books:\n");
        boolean any = false;
        for (Book b : books) {
            if (b.amountAvailable > 0) {
                sb.append("- ").append(b.title).append(" (").append(b.amountAvailable).append(")\n");
                any = true;
            }
        }
        if (!any) sb.append("None currently available.");
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    //Search Book Section
    static void searchBookGUI() {
        String input = askText("Enter book name (full or partial):");
        if (input == null) return;

        List<Book> matches = ReturnBook.findMatches(input);
        List<Integer> borrowed = SearchBook.findBorrowMatches(input);
        if (matches.isEmpty() && borrowed.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No matching books found.");
            return;
        }

        StringBuilder sb = new StringBuilder("Matching books:\n");
        for (Book b : matches)
            sb.append("- ").append(b.title).append(" / ").append(b.category)
                    .append(" / available: ").append(b.amountAvailable).append("\n");

        if (!borrowed.isEmpty()) {
            sb.append("\nBorrowing records:\n");
            for (int idx : borrowed)
                sb.append("- ").append(BorrowBook.recordTitles[idx]).append(" borrowed by ")
                        .append(BorrowBook.recordNames[idx]).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
}
