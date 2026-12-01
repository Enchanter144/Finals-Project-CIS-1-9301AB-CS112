import java.util.Scanner;

// ==========================================================
//  BORROW BOOK
// ==========================================================
public class BorrowBook {
    // Access types: the same position in each array describes the same type
    static final String[] ACCESS_NAMES = {"Overnight", "Multi-Day", "Monthly"};
    static final int[] ACCESS_RATES = {50, 100, 1000};
    static final boolean[] ACCESS_PER_DAY = {false, true, false}; // true = rate x days

    // Borrow records (one slot per copy in the library, so it never runs out)
    static String[] recordTitles = new String[totalCopies()];
    static String[] recordNames = new String[totalCopies()];
    static int[] recordCopies = new int[totalCopies()];
    static int recordCount = 0;

    static int totalCopies() {
        int total = 0;
        for (int i = 0; i < Book.bookInventory.length; i++) {
            total += Book.bookInventory[i].amountAvailable;
        }
        return total;
    }

    // Entry point called from the main method (case 1)
    public static void run() {
        borrowBook(new Scanner(System.in));
    }

    // Same thing, but reuses the Scanner the main method already opened
    public static void run(Scanner kbd) {
        borrowBook(kbd);
    }

    // ARRAY 1: every category in the inventory, no duplicates
    public static String[] getCategories() {
        String[] temp = new String[Book.bookInventory.length];
        int count = 0;
        for (int i = 0; i < Book.bookInventory.length; i++) {
            boolean exists = false;
            for (int j = 0; j < count; j++) {
                if (temp[j].equals(Book.bookInventory[i].category)) exists = true;
            }
            if (!exists) {
                temp[count] = Book.bookInventory[i].category;
                count++;
            }
        }
        String[] result = new String[count];
        for (int i = 0; i < count; i++) result[i] = temp[i];
        return result;
    }

    // All the books of one category
    public static Book[] getBooksInCategory(String category) {
        int count = 0;
        for (int i = 0; i < Book.bookInventory.length; i++) {
            if (Book.bookInventory[i].category.equals(category)) count++;
        }
        Book[] result = new Book[count];
        int pos = 0;
        for (int i = 0; i < Book.bookInventory.length; i++) {
            if (Book.bookInventory[i].category.equals(category)) {
                result[pos] = Book.bookInventory[i];
                pos++;
            }
        }
        return result;
    }

    public static boolean isAvailable(Book book) {
        return book.amountAvailable > 0;
    }

    // ARRAY 4: status of every book in the array (same order)
    public static String[] getStatuses(Book[] books) {
        String[] statuses = new String[books.length];
        for (int i = 0; i < books.length; i++) {
            if (isAvailable(books[i])) statuses[i] = "Available";
            else statuses[i] = "Not Available";
        }
        return statuses;
    }

    // Overnight = 50 | Multi-Day = 100 x days | Monthly = 1000
    public static int calculateCost(int access, int days) {
        if (ACCESS_PER_DAY[access - 1]) return ACCESS_RATES[access - 1] * days;
        return ACCESS_RATES[access - 1];
    }

    // Lowest copy number of this book that nobody has borrowed yet
    public static int getFreeCopyNumber(Book book) {
        int copy = 1;
        for (int i = 0; i < recordCount; i++) {
            if (recordTitles[i].equals(book.title) && recordCopies[i] == copy) {
                copy++;
                i = -1; // check again with the new copy number
            }
        }
        return copy;
    }

    // Assigns the name to an available copy. Returns the copy number (0 if it failed).
    public static int processBorrow(Book book, String name) {
        if (book == null || name.equals("") || !isAvailable(book) || recordCount >= recordNames.length) return 0;
        int copy = getFreeCopyNumber(book);
        recordTitles[recordCount] = book.title;
        recordNames[recordCount] = name;
        recordCopies[recordCount] = copy;
        recordCount++;
        book.amountAvailable--;
        return copy;
    }

    // Used by Return Book: removes this borrower's record and gives the copy back.
    public static boolean returnCopy(Book book, String name) {
        for (int i = 0; i < recordCount; i++) {
            if (recordTitles[i].equals(book.title) && recordNames[i].equalsIgnoreCase(name)) {
                for (int j = i; j < recordCount - 1; j++) {
                    recordTitles[j] = recordTitles[j + 1];
                    recordNames[j] = recordNames[j + 1];
                    recordCopies[j] = recordCopies[j + 1];
                }
                recordCount--;
                book.amountAvailable++;
                return true;
            }
        }
        return false;
    }

    // Keeps asking until the user types a whole number from min to max
    public static int readInt(Scanner sc, String prompt, int min, int max) {
        int value = min - 1;
        while (value < min || value > max) {
            System.out.print(prompt);
            if (sc.hasNextInt()) value = sc.nextInt();
            sc.nextLine();
            if (value < min || value > max) System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
        }
        return value;
    }

    // Keeps asking until the payment is a whole number that covers the cost
    public static int readPayment(Scanner sc, int cost) {
        int payment = -1;
        while (payment < cost) {
            System.out.print("Please enter payment amount (₱" + cost + "): ");
            if (sc.hasNextInt()) {
                payment = sc.nextInt();
                if (payment < cost) System.out.println("Insufficient payment. Please enter at least ₱" + cost + ".");
            } else {
                System.out.println("Invalid input. Numbers only, please.");
            }
            sc.nextLine();
        }
        return payment;
    }

    public static void borrowBook(Scanner sc) {
        // 1. Category
        String[] categories = getCategories();
        System.out.println("\nBook Categories");
        for (int i = 0; i < categories.length; i++) System.out.println((i + 1) + ". " + categories[i]);
        String category = categories[readInt(sc, "Enter category number: ", 1, categories.length) - 1];

        // 2. Books and their status
        Book[] books = getBooksInCategory(category);
        String[] statuses = getStatuses(books);
        System.out.println(category + " Books:");
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i].title + " - " + statuses[i] + " " + books[i].amountAvailable);
        }
        // Stop early if every book in this category is taken (otherwise the user would be stuck)
        boolean anyAvailable = false;
        for (int i = 0; i < books.length; i++) {
            if (isAvailable(books[i])) anyAvailable = true;
        }
        if (!anyAvailable) {
            System.out.println("Sorry, no books in this category are available right now.");
            return;
        }
        Book book = null;
        while (book == null) {
            Book pick = books[readInt(sc, "Enter book number to borrow: ", 1, books.length) - 1];
            if (isAvailable(pick)) book = pick;
            else System.out.println("That book is not available. Please choose another.");
        }

        // 3. Access type (Overnight, Multi-Day, Monthly), days only for per-day types, name
        System.out.println("Choose Access Type");
        for (int i = 0; i < ACCESS_NAMES.length; i++) {
            if (ACCESS_PER_DAY[i]) System.out.println((i + 1) + ". " + ACCESS_NAMES[i] + " (₱" + ACCESS_RATES[i] + " per day)");
            else System.out.println((i + 1) + ". " + ACCESS_NAMES[i] + " (₱" + ACCESS_RATES[i] + " flat rate)");
        }
        int access = readInt(sc, "Enter access type number: ", 1, ACCESS_NAMES.length);
        int days = 1;
        if (ACCESS_PER_DAY[access - 1]) days = readInt(sc, "Enter number of days: ", 1, Integer.MAX_VALUE / ACCESS_RATES[access - 1]);
        String name = "";
        while (name.equals("")) {
            System.out.print("Enter Borrower Name: ");
            name = sc.nextLine().trim();
            if (name.equals("")) System.out.println("Name cannot be empty.");
        }

        // 4. Process
        if (processBorrow(book, name) == 0) {
            System.out.println("Unable to borrow this book.");
            return;
        }
        int cost = calculateCost(access, days);

        // 5. Output
        System.out.println("Borrowing Summary");
        System.out.println("Book: " + book.title);
        System.out.println("Category: " + category);
        System.out.println();
        if (ACCESS_PER_DAY[access - 1]) {
            System.out.println("Access Type: " + ACCESS_NAMES[access - 1] + " (" + days + " days)");
        } else {
            System.out.println("Access Type: " + ACCESS_NAMES[access - 1]);
        }
        System.out.println("Borrower: " + name);
        if (ACCESS_PER_DAY[access - 1]) {
            System.out.println("Total Cost: ₱" + ACCESS_RATES[access - 1] + " * " + days + " = ₱" + cost);
        } else {
            System.out.println("Total Cost: ₱" + cost);
        }

        // 6. Payment
        System.out.println("Payment");
        int payment = readPayment(sc, cost);
        System.out.println("Payment Successful!");
        System.out.println("Change Due: ₱" + (payment - cost));
        System.out.println("Borrowing Confirmed");
        System.out.println("Book '" + book.title + "' is now borrowed by " + name + ".");
    }
}
