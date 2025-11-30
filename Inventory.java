import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


public class Inventory {
    private List<Book> mainInventory;
    private List<Book> lendingInventory;

    public Inventory() {
        this.mainInventory = new ArrayList<>();
        this.lendingInventory = new LinkedList<>();
    }

    //Create new book and add it to the inventory
    public void addBook(String id, String title, String author, String isbn, int pages) {
        Book newBook = new Book(id, title, author, isbn, pages);
        this.mainInventory.add(newBook);

        System.out.print("Book added to inventory");
        newBook.printBookInfo();
    }

    //Search By Title
    public void searchByTitle(String title) {
        List<Book> matchingBooks = new ArrayList<>();
        String searchTitle = title.toLowerCase();

        //Searching for book title in main inventory and adds to matching inventory if found
        for (Book book : this.mainInventory) {
            String bookTitle = book.getBookTitle().toLowerCase();

            if (bookTitle.contains(searchTitle)) {
                matchingBooks.add(book);
            }
        }

        //Results of search
        if (matchingBooks.isEmpty()) {
            System.out.println("No books found in current inventory matching: " + title);
        } else {
            System.out.println("Found " + matchingBooks.size() + " matching books in available inventory");
            for (Book foundBook : matchingBooks){
                foundBook.printBookInfo();
            }
        }
    }

    //Borrow book from library
    public String borrowBook(String id) {
        Book bookToBorrow = null;

        //Search Inventory
        for(Book book : this.mainInventory) {
            if (book.getBookID().equals(id)) {
                bookToBorrow = book;
                break;
            }
        }

        //Check availability and remove book
        if (bookToBorrow != null) {
            this.mainInventory.remove(bookToBorrow);
            this.lendingInventory.add(bookToBorrow);
            return "Book Checked out!";
        } else {
            if (this.isBookLent(id)) {
                return "Book is currently checked out";
            } else {
                return "Book is not in the library inventory.";
            }
        }
    }

    //Return book to library
    public String returnBook(String id) {
        Book bookToReturn = null;

        //Search Lending Inventory
        for(Book book : this.lendingInventory) {
            if (book.getBookID().equals(id)) {
                bookToReturn = book;
                break;
            }
        }

        //Check availability and remove book
        if (bookToReturn != null) {
            this.lendingInventory.remove(bookToReturn);
            this.mainInventory.add(bookToReturn);
            return "Book has been returned!";
        } else {
            return "Book is not currently checked out.";
        }
    }  
    
    //Print Complete Inventory
    public void printAll(){
        for (Book printBook : mainInventory) {
            printBook.printBookInfo();
        }
    }

    private boolean isBookLent(String id) {
        for (Book book : this.lendingInventory) {
            if (book.getBookID().equals(id)) {
                return true;
            }
        }
        return false;
    }

}
