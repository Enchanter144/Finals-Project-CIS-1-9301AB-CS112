import java.util.*;
public class LibraryManagementSystemSimulation {
    static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);

        for (int i = 1; 0 < i;) {//loop forever
            //Calls the static method "printSelection" under the class "UserMenu" and stores the retun value to the integer "userChoice"
            int userChoice = UserMenu.printSelection(kbd);


            //Operate through methods and classes
            //all we should need to do is call your class

            //make one public static run() method to run your whole program
            //so we can avoid clutter here in the main method
            switch (userChoice) {
                case 1:
                    BorrowBook.run();
                    break;
                case 2:
                    ReturnBook.run();
                    break;
                case 3:
                    CheckAvailableBooks.run();
                    break;
                case 4:
                    SearchBook.run();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
