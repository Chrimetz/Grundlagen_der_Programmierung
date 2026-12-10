package Lecture.Library;

public class Book {
    private String isbn;
    private String title;
    private String Author;
    private boolean isAvailabe = true;
    private Person borrowedBy = null;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.Author = author;
    }

    public String getISBN() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return Author;
    }

    public void borrow(Person person) {
        if (!this.isAvailabe){
            throw new IllegalStateException("Book is not available for borrowing.");
        }
        this.isAvailabe = false;
        this.borrowedBy = person;
    }

    public Person getBorrowedBy() {
        return borrowedBy;
    }
}
