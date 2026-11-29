import java.util.*;
public class UserMenu {
public static int printSelection(Scanner kbd){
    System.out.println("Welcome to the City Library System");
    System.out.println("1. Borrow Book");
    System.out.println("2. Return Book");
    System.out.println("3. Check Available Books");
    System.out.println("4. Search Book");
    System.out.println("5. Exit");
    System.out.println("Enter your choice (1-5): 1");
    int userChoice = Integer.parseInt(kbd.nextLine());
    return userChoice;//use this as the deciding factor whether they are calling your class
    //IE; if user inputs "1" then they are calling "BorrowBook", if 2 they are calling "ReturnBook" and etc
    //This has already been implemented in the main method, go look at that instead
}
}
