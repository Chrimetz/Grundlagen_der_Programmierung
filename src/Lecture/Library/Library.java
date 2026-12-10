package Lecture.Library;

import java.util.ArrayList;
import java.util.HashMap;

public class Library {
    HashMap<String, Book> books = new HashMap<>();

    public void addBook(String title, Book book) {
        books.put(book.getISBN(), book);
    }

    public Book getBookByISBN(String isbn) {
        return books.get(isbn);
    }

    public ArrayList<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> availableBooks = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getBorrowedBy() == null) {
                availableBooks.add(book);
            }
        }
        return availableBooks;
    }

    public ArrayList<Book> getBorrowedBooks() {
        ArrayList<Book> borrowedBooks = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getBorrowedBy() != null) {
                borrowedBooks.add(book);
            }
        }
        return borrowedBooks;
    }

    public ArrayList<Book> getBorrowedBooks(Person person) {
        ArrayList<Book> borrowedBooks = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getBorrowedBy() == person  ) {
                borrowedBooks.add(book);
            }
        }
        return borrowedBooks;
    }
}
