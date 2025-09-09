import java.util.*;

class Book {
    String title;
    String author;
    String isbn;
    boolean isAvailable;

    //Default constructor 
    Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.isbn = "0000";
        this.isAvailable = true;
    }

    //Constructor with title and author
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isbn = "0000";
        this.isAvailable = true;
    }

    //Constructor 
    Book(String title, String author, String isbn, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = isAvailable;
    }

    void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println(title + " has been borrowed.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println(title + " has been returned.");
        } else {
            System.out.println(title + " was not borrowed.");
        }
    }

    // Display 
    void displayBookInfo() {
        System.out.println("----- Book Info -----");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
        System.out.println("---------------------");
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("1984", "George Orwell");
        Book b3 = new Book("The Alchemist", "Paulo Coelho", "12345", true);

        b1.borrowBook();
        b1.displayBookInfo();

        b2.borrowBook();
        b2.displayBookInfo();

        b2.returnBook();
        b2.displayBookInfo();

        b3.displayBookInfo();
    }
}
