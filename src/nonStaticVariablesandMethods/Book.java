package nonStaticVariablesandMethods;

public class Book {
    String bookTitle;
    String author;
    String isbn;

    public void addBookDetails(String bookTitle, String author, String isbn) {
        this.bookTitle = bookTitle;
        this.author = author;
        this.isbn = isbn;
    }

    public String displayDetails() {
        return "Title: " + bookTitle + ", Author: " + author + ", ISBN: " + isbn;
    }

    public static void main(String[] args) {
        Book book = new Book();
        book.addBookDetails("1984", "George Orwell", "978-0451524935");
        System.out.println(book.displayDetails());
    }
}