package com.main;

import java.util.Scanner;

public class Main {
public static void main(String[] args) {
	Library library = new Library();
    Scanner sc = new Scanner(System.in);

    // Adding sample books
    library.addBook(new Book("Java Programming", "James Gosling"));
    library.addBook(new Book("Data Structures", "Mark Allen"));
    library.addBook(new Book("OOP Concepts", "Grady Booch"));

    int choice;
    do {
        System.out.println("\n=== Library Menu ===");
        System.out.println("1. Show Books");
        System.out.println("2. Issue Book");
        System.out.println("3. Return Book");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
        choice = sc.nextInt();
        sc.nextLine(); // consume newline

        switch (choice) {
            case 1:
                library.showBooks();
                break;
            case 2:
                System.out.print("Enter book title to issue: ");
                String issueTitle = sc.nextLine();
                library.issueBook(issueTitle);
                break;
            case 3:
                System.out.print("Enter book title to return: ");
                String returnTitle = sc.nextLine();
                library.returnBook(returnTitle);
                break;
            case 4:
                System.out.println("Exiting system...");
                break;
            default:
                System.out.println("Invalid choice. Try again.");
        }
    } while (choice != 4);

}
}
