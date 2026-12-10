package Lecture.Library;

import java.util.ArrayList;

public class main {


    public static void main(String[] args) {
        Library library = new Library();
        Person person1 = new Person("Alice", " ");
        Person person2 = new Person("Bob", " ");

        Book book1 = new Book("978-3-16-148410-0", "Book 1", "Author 1");
        Book book2 = new Book("978-1-23-456789-7", "Book 2", "Author 2");
        Book book3 = new Book("978-0-12-345678-9", "Book 3", "Author 3");

        library.addBook(book1.getISBN(), book1);
        library.addBook(book2.getISBN(), book2);
        library.addBook(book3.getISBN(), book3);

        ArrayList<Book> availableBooks = library.getAvailableBooks();
        System.out.println("Available books:");
        for (Book book : availableBooks) {
            System.out.println(book.getTitle() + " by " + book.getAuthor());
        }

        person1.borrowBook(book1);
        person2.borrowBook(book2);

        ArrayList<Book> borrowedBooksByPerson1 = library.getBorrowedBooks(person1);
        System.out.println("\nBooks borrowed by " + person1.getName() + ":");
        for (Book book : borrowedBooksByPerson1) {
            System.out.println(book.getTitle() + " by " + book.getAuthor());
        }

        ArrayList<Book> borrowedBooksByPerson2 = library.getBorrowedBooks(person2);
        System.out.println("\nBooks borrowed by " + person2.getName() + ":");
        for (Book book : borrowedBooksByPerson2) {
            System.out.println(book.getTitle() + " by " + book.getAuthor());
        }

        ArrayList<Book> allBorrowedBooks = library.getBorrowedBooks();
        System.out.println("\nAll borrowed books:");
        for (Book book : allBorrowedBooks) {
            System.out.println(book.getTitle() + " by " + book.getAuthor() + " borrowed by " + book.getBorrowedBy().getName());
        }
    }
}
