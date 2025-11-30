import java.util.InputMismatchException;
import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Inventory inventory = new Inventory();
        Boolean isRunning = true;

        while (isRunning) {
            try {
                System.out.println("Enter your choice (1-6): " + "\n"
                    + "1: Add Book" + "\n" + "2: Borrow Book" + "\n"
                    + "3: Return Book" + "\n" + "4: Search By Title" + "\n"
                    + "5: Print Available Books" + "\n" + "6: Exit System"
                );
                int choice = scnr.nextInt();
                scnr.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("\n---Add New Book---");
                        
                        System.out.print("Enter book ID: ");
                        String id = scnr.nextLine();

                        System.out.print("Enter book title: ");
                        String title = scnr.nextLine();

                        System.out.print("Enter book author: ");
                        String author = scnr.nextLine();

                        System.out.print("Enter ISBN number: ");
                        String isbn = scnr.nextLine();

                        try {
                            System.out.print("Enter number of pages: ");
                            int pages = scnr.nextInt();
                            scnr.nextLine();
                            inventory.addBook(id, title, author, isbn, pages);
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input for number of pages. Book not added to inventory");
                            scnr.nextLine();

                        }
                        break;
                    
                    case 2:
                        System.out.println("\n---Borrow Book From Library---");

                        System.out.print("Enter the ID of the book to borrow: ");
                        String borrowedBook = scnr.nextLine();

                        String borrowResult = inventory.borrowBook(borrowedBook);
                        System.out.println(borrowResult);

                        break;

                    case 3:
                        System.out.println("\n---Return Book to Library---");

                        System.out.print("Enter the ID of the book to return: ");
                        String bookReturn = scnr.nextLine();

                        String returnResult = inventory.returnBook(bookReturn);
                        System.out.println(returnResult);

                        break;

                    case 4:
                        System.out.println("\n---Search By Title---");

                        System.out.print("Enter the title of the book to search: ");
                        String titleSearch = scnr.nextLine();

                        inventory.searchByTitle(titleSearch);

                        break;

                    case 5:
                        System.out.println("\n---Available Inventory---");
                        inventory.printAll();
                        break;

                    case 6:
                        isRunning = false;
                        break;

                    default: 
                        System.out.println("Invalid Entry: Please Selecet number between 1 and 6");
                        break; 
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input for menu selection. Please select a number between 1 and 6");
                scnr.nextLine();
            }
        }

        System.out.println("\nExiting the program. Goodbye!");
        scnr.close();

    }
    
}
