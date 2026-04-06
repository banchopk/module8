package com.example.module8;

import java.util.ArrayList;

public class Inventory {

    private ArrayList<Book> mainInventory = new ArrayList<>();
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    // Add book
    public void addBook(Book book) {
        mainInventory.add(book);
        System.out.println("Book has been added to the library.");
    }

    // Borrow book
    public void borrowBook(int id) {
        for (Book b : mainInventory) {
            if (b.getId() == id) {
                borrowedBooks.add(b);
                mainInventory.remove(b);
                System.out.println("Successfully borrowed book.");
                return;
            }
        }
        System.out.println("Book not found or already borrowed.");
    }

    // Return book
    public void returnBook(int id) {
        for (Book b : borrowedBooks) {
            if (b.getId() == id) {
                mainInventory.add(b);
                borrowedBooks.remove(b);
                System.out.println("Book successfully returned.");
                return;
            }
        }
        System.out.println("Book not found in borrowed list.");
    }

    // Print all books
    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("No available books.");
            return;
        }

        for (Book b : mainInventory) {
            b.printBookInfo();
        }
    }

    // Search by title
    public void searchByTitle(String title) {
        boolean found = false;

        for (Book b : mainInventory) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                b.printBookInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching book found...");
        }
    }
}
