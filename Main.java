package com.example.module8;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Inventory inventory = new Inventory();

        int choice;

        do {
            System.out.println("\n1. Add Book\n2. Borrow Book\n3. Return Book");
            System.out.println("4. Search by Title\n5. Print All Books\n6. Exit");
            System.out.print("Choose an option: ");

            try {
                choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter ID: ");
                        int id = input.nextInt(); input.nextLine();

                        System.out.print("Enter Title: ");
                        String title = input.nextLine();

                        System.out.print("Enter Author: ");
                        String author = input.nextLine();

                        System.out.print("Enter ISBN: ");
                        String isbn = input.nextLine();

                        System.out.print("Enter Pages: ");
                        int pages = input.nextInt();

                        inventory.addBook(new Book(id, title, author, isbn, pages));
                    }
                    case 2 -> {
                        System.out.print("Enter Book ID to borrow: ");
                        inventory.borrowBook(input.nextInt());
                    }
                    case 3 -> {
                        System.out.print("Enter Book ID to return: ");
                        inventory.returnBook(input.nextInt());
                    }
                    case 4 -> {
                        System.out.print("Enter title to search: ");
                        inventory.searchByTitle(input.nextLine());
                    }
                    case 5 -> inventory.printAll();
                    case 6 -> System.out.println("Goodbye!");
                    default -> System.out.println("Invalid option.");
                }

            } catch (Exception e) {
                System.out.println("Invalid input.");
                input.nextLine();
                choice = 0;
            }

        } while (choice != 6);

        input.close();
    }
}