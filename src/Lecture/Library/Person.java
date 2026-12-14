package Lecture.Library;

import java.lang.classfile.Interfaces;

public class Person {
    private String name;
    private String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void borrowBook(Book book) {
        if (book.getBorrowedBy() != null) {
            throw new IllegalStateException("Book is already borrowed by " + book.getBorrowedBy().getName());
        }
        book.borrow(this);
    }
}

