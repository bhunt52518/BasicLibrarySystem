public class Book {
    private String bookID;
    private String bookTitle;
    private String bookAuthor;
    private String bookISBN;
    private int bookPages;

    public Book() {
        this.bookID = "N/A";
        this.bookTitle = "N/A";
        this.bookAuthor = "N/A";
        this.bookISBN = "N/A";
        this.bookPages = 0;
    }

    public Book(String bookID, String bookTitle, String bookAuthor, String bookISBN, int bookPages) {
        this.bookID = bookID;
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookISBN = bookISBN;
        this.bookPages = bookPages;
    }

    public String getBookID() {
        return bookID;
    }
    
    public String getBookTitle() {
        return bookTitle;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public String getBookISBN() {
        return bookISBN;
    }

    public int getBookPages() {
        return bookPages;
    }

    public void setBookID(String bookID) {
        this.bookID = bookID;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
    }

    public void setBookISBN(String bookISBN) {
        this.bookISBN = bookISBN;
    }

    public void setBookPages(int bookPages) {
        this.bookPages = bookPages;
    }

    @Override
    public String toString() {
        return "\n"
            + "Title: " + bookTitle + " \n"
            + "Author: " + bookAuthor + "\n"
            + "Pages: " + bookPages + "\n"
            + "Book ID: " + bookID + "\n"
            + "ISBN: " + bookISBN;
    }

    public void printBookInfo() {
        System.out.println(this.toString());
    }
}
